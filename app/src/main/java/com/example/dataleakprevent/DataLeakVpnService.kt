package com.example.dataleakprevent

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.net.VpnService
import android.content.pm.ServiceInfo
import android.os.ParcelFileDescriptor
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import android.security.NetworkSecurityPolicy
import com.example.dataleakprevent.TrafficUsageProvider

class DataLeakVpnService : VpnService() {

    companion object {
        private const val TAG = "DataLeakVpnService"
    private const val MONITOR_INTERVAL_MS = 5_000L
    private const val MIN_TOTAL_BYTES_THRESHOLD = 64L
    private const val SUSPICIOUS_UPLOAD_THRESHOLD_BYTES = 2 * 1024L
    private const val SUSPICIOUS_DOWNLOAD_THRESHOLD_BYTES = 2 * 1024L
    private const val LARGE_UPLOAD_THRESHOLD_BYTES = 256 * 1024L
    private const val LARGE_DOWNLOAD_THRESHOLD_BYTES = 256 * 1024L
    private const val ALERT_COOLDOWN_MS = 60_000L
        private const val NETWORK_STATS_LOOKBACK_MS = MONITOR_INTERVAL_MS * 2
        private const val APP_REFRESH_INTERVAL_MS = 5 * 60 * 1_000L
        private const val NOTIFICATION_CHANNEL_ID = "data_leak_monitor"
        private const val NOTIFICATION_ID = 1001
    }

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val usageCache = ConcurrentHashMap<Int, TrafficUsageProvider.Snapshot>()
    private val lastAlertAt = ConcurrentHashMap<Int, Long>()
    private val database by lazy { AppDatabase.getDatabase(applicationContext) }
    private val leakEventDao by lazy { database.leakEventDao() }
    private val securityPolicy: NetworkSecurityPolicy? by lazy {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) NetworkSecurityPolicy.getInstance() else null
    }
    private val trafficProvider by lazy { TrafficUsageProvider(applicationContext) }
    private var monitorJob: Job? = null
    private var cachedApps: List<ApplicationInfo> = emptyList()
    private var lastAppScanTimestamp: Long = 0L
    private var vpnInterface: ParcelFileDescriptor? = null

    override fun onCreate() {
        super.onCreate()
        startForegroundWithType()
    }

    private fun startForegroundWithType() {
        val notification = buildForegroundNotification()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(
                NOTIFICATION_ID,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
            )
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.i(TAG, "VPN service start request (startId=$startId)")
        Log.i(TAG, "Usage access granted? ${TrafficUsageProvider.hasUsageAccess(applicationContext)}")
        if (monitorJob == null) {
            startVpnTunnel()
            monitorJob = serviceScope.launch {
                while (isActive) {
                    try {
                        checkForPotentialLeaks()
                    } catch (t: Throwable) {
                        Log.e(TAG, "Leak monitoring failed", t)
                    }
                    delay(MONITOR_INTERVAL_MS)
                }
            }
        }
        return START_STICKY
    }

    private fun startVpnTunnel() {
        if (vpnInterface != null) return
        try {
            val builder = Builder()
                .setSession(getString(R.string.app_name))
                .setMtu(1500)
                .addAddress("10.0.0.2", 32)
            runCatching { builder.addAllowedApplication(packageName) }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                builder.setMetered(false)
            }
            vpnInterface = builder.establish()
        } catch (t: Throwable) {
            Log.e(TAG, "Failed to create VPN interface", t)
        }
    }

    private suspend fun checkForPotentialLeaks() {
        val now = System.currentTimeMillis()
        val apps = getCandidateApps(now)
        Log.d(TAG, "Monitor tick: scanning ${apps.size} candidate apps")

        for (appInfo in apps) {
            val uid = appInfo.uid
            val previousSnapshot = usageCache[uid]
            val result = trafficProvider.computeDelta(uid, previousSnapshot, now, NETWORK_STATS_LOOKBACK_MS)
            if (result == null) {
                if (previousSnapshot == null) {
                    Log.v(TAG, "No traffic data provider available for uid=$uid pkg=${appInfo.packageName}")
                }
                continue
            }

            val snapshot = result.snapshot
            if (snapshot != null) {
                if (snapshot.source == TrafficUsageProvider.Source.TRAFFIC_STATS) {
                    usageCache[uid] = snapshot
                } else {
                    // For NetworkStats we treat each window as independent; avoid accumulating zeros.
                    usageCache.remove(uid)
                }
            }

            val deltaTx = result.deltaTx
            val deltaRx = result.deltaRx
            if (deltaTx == 0L && deltaRx == 0L && appInfo.packageName == "com.example.leakyapp") {
                Log.v(TAG, "Zero delta for leaky app using ${snapshot?.source}")
            }
            if (deltaTx < 0L || deltaRx < 0L) continue
            if (deltaTx <= 0L && deltaRx <= 0L) continue

            val totalBytes = deltaTx + deltaRx
            if (totalBytes < MIN_TOTAL_BYTES_THRESHOLD) {
                if (totalBytes > 0L) {
                    Log.v(TAG, "Ignoring small transfer pkg=${appInfo.packageName} tx=$deltaTx rx=$deltaRx")
                }
                continue
            }

            Log.d(TAG, "uid=$uid pkg=${appInfo.packageName} deltaTx=$deltaTx deltaRx=$deltaRx")

            val intervalSeconds = (MONITOR_INTERVAL_MS / 1000L).toInt().coerceAtLeast(1)
            val reasons = mutableListOf<String>()
            reasons += getString(
                R.string.leak_reason_transfer_summary,
                formatBytes(deltaTx),
                formatBytes(deltaRx),
                intervalSeconds
            )

            if (deltaTx >= SUSPICIOUS_UPLOAD_THRESHOLD_BYTES) {
                reasons += getString(R.string.leak_reason_suspicious_upload, formatBytes(deltaTx))
            }
            if (deltaRx >= SUSPICIOUS_DOWNLOAD_THRESHOLD_BYTES) {
                reasons += getString(R.string.leak_reason_suspicious_download, formatBytes(deltaRx))
            }
            if (allowsCleartext(appInfo.packageName) && deltaTx > 0L) {
                reasons += getString(R.string.leak_reason_cleartext_allowed)
            }
            if (deltaTx >= LARGE_UPLOAD_THRESHOLD_BYTES) {
                reasons += getString(R.string.leak_reason_large_upload, formatBytes(deltaTx))
            }
            if (deltaRx >= LARGE_DOWNLOAD_THRESHOLD_BYTES) {
                reasons += getString(R.string.leak_reason_large_download, formatBytes(deltaRx))
            }

            val lastAlertTime = lastAlertAt[uid] ?: 0L
            if (now - lastAlertTime < ALERT_COOLDOWN_MS) continue

            lastAlertAt[uid] = now

            val packageName = appInfo.packageName
            val appLabel = resolveAppLabel(appInfo)
            val details = buildString {
                append("app=").append(packageName)
                append("; label=").append(sanitizeDetailValue(appLabel))
                append("; tx=").append(formatBytes(deltaTx))
                append("; rx=").append(formatBytes(deltaRx))
            }

            val event = LeakEvent(
                timestamp = now,
                type = "NETWORK",
                details = details,
                hashedPII = "",
                reason = reasons.joinToString(separator = "; ")
            )

            try {
                leakEventDao.insert(event)
                
                // Show notification for network leak
                NotificationHelper.showNetworkLeakNotification(
                    context = this@DataLeakVpnService,
                    appName = appLabel,
                    appPackage = packageName,
                    bytesTransmitted = deltaTx,
                    endpoint = null // VPN doesn't capture endpoint info
                )
            } catch (t: Throwable) {
                Log.e(TAG, "Failed to persist network leak event", t)
            }

            Log.w(TAG, "Potential leak from ${appInfo.packageName}: ${event.reason}")
        }
    }

    private fun getCandidateApps(now: Long): List<ApplicationInfo> {
        if (cachedApps.isNotEmpty() && now - lastAppScanTimestamp < APP_REFRESH_INTERVAL_MS) {
            return cachedApps
        }

        val excludedPackages = setOf(packageName)
        val apps = packageManager.getInstalledApplications(0)
            .filter { app ->
                (app.flags and ApplicationInfo.FLAG_SYSTEM) == 0 && app.packageName !in excludedPackages
            }
        Log.i(TAG, "Discovered ${apps.size} installed user apps for monitoring")
        cachedApps = apps
        lastAppScanTimestamp = now
        return apps
    }

    private fun allowsCleartext(packageName: String): Boolean {
        val policy = securityPolicy ?: return true
        return try {
            policy.isCleartextTrafficPermitted(packageName)
        } catch (_: Throwable) {
            policy.isCleartextTrafficPermitted
        }
    }

    private fun resolveAppLabel(appInfo: ApplicationInfo): String {
        return try {
            val rawLabel = packageManager.getApplicationLabel(appInfo).toString()
            if (rawLabel.isBlank()) appInfo.packageName else rawLabel
        } catch (_: Throwable) {
            appInfo.packageName
        }
    }

    private fun sanitizeDetailValue(raw: String): String = raw
        .replace(";", " ")
        .replace(",", " ")
        .replace("\n", " ")
        .trim()

    private fun formatBytes(bytes: Long): String {
        if (bytes < 1024L) return "${bytes}B"
        val kb = bytes / 1024.0
        if (kb < 1024) return String.format(Locale.US, "%.1fKB", kb)
        val mb = kb / 1024.0
        if (mb < 1024) return String.format(Locale.US, "%.1fMB", mb)
        val gb = mb / 1024.0
        return String.format(Locale.US, "%.1fGB", gb)
    }

    private fun buildForegroundNotification(): Notification {
        val manager = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                NOTIFICATION_CHANNEL_ID,
                "Data leak monitor",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Monitors network usage for suspicious patterns"
            }
            manager?.createNotificationChannel(channel)
        }

        val launchIntent = packageManager.getLaunchIntentForPackage(packageName)
        val pendingIntent = launchIntent?.let {
            val flags = PendingIntent.FLAG_UPDATE_CURRENT or
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PendingIntent.FLAG_IMMUTABLE else 0
            PendingIntent.getActivity(
                this,
                0,
                it,
                flags
            )
        }

        return NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_warning)
            .setContentTitle(getString(R.string.app_name))
            .setContentText(getString(R.string.network_switch))
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }

    override fun onDestroy() {
        monitorJob?.cancel()
        serviceScope.cancel()
        try {
            vpnInterface?.close()
        } catch (_: Throwable) {
        }
        vpnInterface = null
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            stopForeground(STOP_FOREGROUND_REMOVE)
        } else {
            @Suppress("DEPRECATION")
            stopForeground(true)
        }
        super.onDestroy()
    }
}
