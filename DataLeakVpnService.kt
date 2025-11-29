package com.example.dataleakprevent

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.net.TrafficStats
import android.net.VpnService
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

class DataLeakVpnService : VpnService() {

    companion object {
        private const val TAG = "DataLeakVpnService"
        private const val MONITOR_INTERVAL_MS = 5_000L
        private const val UPLOAD_ALERT_THRESHOLD_BYTES = 512 * 1024L  // 512 KB
        private const val LARGE_UPLOAD_THRESHOLD_BYTES = 2 * 1024 * 1024L  // 2 MB
        private const val ALERT_COOLDOWN_MS = 60_000L
        private const val APP_REFRESH_INTERVAL_MS = 5 * 60 * 1_000L
        private const val NOTIFICATION_CHANNEL_ID = "data_leak_monitor"
        private const val NOTIFICATION_ID = 1001
    }

    private data class TrafficSnapshot(val txBytes: Long, val rxBytes: Long, val timestamp: Long)

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val usageCache = ConcurrentHashMap<Int, TrafficSnapshot>()
    private val lastAlertAt = ConcurrentHashMap<Int, Long>()
    private val database by lazy { AppDatabase.getDatabase(applicationContext) }
    private val leakEventDao by lazy { database.leakEventDao() }
    private val securityPolicy: NetworkSecurityPolicy? by lazy {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) NetworkSecurityPolicy.getInstance() else null
    }
    private var monitorJob: Job? = null
    private var cachedApps: List<ApplicationInfo> = emptyList()
    private var lastAppScanTimestamp: Long = 0L

    override fun onCreate() {
        super.onCreate()
        startForeground(NOTIFICATION_ID, buildForegroundNotification())
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (monitorJob == null) {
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

    private suspend fun checkForPotentialLeaks() {
        val now = System.currentTimeMillis()
        val apps = getCandidateApps(now)

        for (appInfo in apps) {
            val uid = appInfo.uid
            val txBytes = TrafficStats.getUidTxBytes(uid)
            val rxBytes = TrafficStats.getUidRxBytes(uid)

            if (txBytes == TrafficStats.UNSUPPORTED.toLong() || rxBytes == TrafficStats.UNSUPPORTED.toLong()) {
                continue
            }

            val snapshot = usageCache[uid]
            usageCache[uid] = TrafficSnapshot(txBytes, rxBytes, now)

            if (snapshot == null) continue

            val deltaTx = txBytes - snapshot.txBytes
            val deltaRx = rxBytes - snapshot.rxBytes
            if (deltaTx <= 0L && deltaRx <= 0L) continue

            val reasons = mutableListOf<String>()
            if (allowsCleartext(appInfo.packageName) && deltaTx > UPLOAD_ALERT_THRESHOLD_BYTES) {
                reasons += "Cleartext traffic allowed; upload ${formatBytes(deltaTx)}"
            }
            if (deltaTx > LARGE_UPLOAD_THRESHOLD_BYTES) {
                reasons += "Large upload ${formatBytes(deltaTx)} in ${MONITOR_INTERVAL_MS / 1000}s"
            }

            if (reasons.isEmpty()) continue

            val lastAlertTime = lastAlertAt[uid] ?: 0L
            if (now - lastAlertTime < ALERT_COOLDOWN_MS) continue

            lastAlertAt[uid] = now

            val event = LeakEvent(
                timestamp = now,
                type = "NETWORK",
                details = "app=${appInfo.packageName}, tx=${formatBytes(deltaTx)}, rx=${formatBytes(deltaRx)}",
                hashedPII = "",
                reason = reasons.joinToString(separator = "; ")
            )

            try {
                leakEventDao.insert(event)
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

        val apps = packageManager.getInstalledApplications(0)
            .filter { app -> (app.flags and ApplicationInfo.FLAG_SYSTEM) == 0 }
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
            )
            channel.description = "Monitors network usage for suspicious patterns"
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
            .setContentTitle("Leak monitor active")
            .setContentText("Watching apps for suspicious data uploads")
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }

    override fun onDestroy() {
        monitorJob?.cancel()
        serviceScope.cancel()
        stopForeground(true)
        super.onDestroy()
    }
}