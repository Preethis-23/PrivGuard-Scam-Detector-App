package com.example.dataleakprevent

import android.app.usage.NetworkStats
import android.app.usage.NetworkStatsManager
import android.app.usage.UsageStatsManager
import android.content.Context
import android.net.ConnectivityManager
import android.net.TrafficStats
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi

class TrafficUsageProvider(private val context: Context) {

    data class Snapshot(
        val txBytes: Long,
        val rxBytes: Long,
        val timestamp: Long,
        val source: Source,
        val samples: Int
    )

    data class Result(
        val deltaTx: Long,
        val deltaRx: Long,
        val snapshot: Snapshot?
    )

    enum class Source { TRAFFIC_STATS, NETWORK_STATS }

    private val statsManager: NetworkStatsManager? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        context.getSystemService(NetworkStatsManager::class.java)
    } else {
        null
    }

    fun computeDelta(uid: Int, previous: Snapshot?, now: Long, windowMs: Long): Result? {
        val txBytes = TrafficStats.getUidTxBytes(uid)
        val rxBytes = TrafficStats.getUidRxBytes(uid)
        if (txBytes != TrafficStats.UNSUPPORTED.toLong() && rxBytes != TrafficStats.UNSUPPORTED.toLong()) {
            val deltaTx = if (previous != null && previous.source == Source.TRAFFIC_STATS) {
                (txBytes - previous.txBytes).coerceAtLeast(0L)
            } else {
                0L
            }
            val deltaRx = if (previous != null && previous.source == Source.TRAFFIC_STATS) {
                (rxBytes - previous.rxBytes).coerceAtLeast(0L)
            } else {
                0L
            }
            val snapshot = Snapshot(
                txBytes = txBytes,
                rxBytes = rxBytes,
                timestamp = now,
                source = Source.TRAFFIC_STATS,
                samples = (previous?.samples ?: 0) + 1
            )
            return Result(deltaTx, deltaRx, snapshot)
        }

        if (!hasUsageAccess(context)) {
            Log.w(TAG, "Missing usage access permission; cannot query NetworkStats for uid=$uid")
            return null
        }

    return queryNetworkStats(uid, previous, now, windowMs)
    }

    @RequiresApi(Build.VERSION_CODES.M)
    private fun queryNetworkStats(
        uid: Int,
        previous: Snapshot?,
        now: Long,
        windowMs: Long
    ): Result? {
        val manager = statsManager ?: return null
        val windowStart = now - windowMs
        var windowTx = 0L
        var windowRx = 0L
        val bucket = NetworkStats.Bucket()

        val networkTypes = mutableListOf(ConnectivityManager.TYPE_WIFI)
        if (ConnectivityManager.TYPE_MOBILE != ConnectivityManager.TYPE_WIFI) {
            networkTypes += ConnectivityManager.TYPE_MOBILE
        }

        for (type in networkTypes) {
            try {
                manager.queryDetailsForUid(
                    type,
                    null,
                    windowStart,
                    now,
                    uid
                ).use { stats ->
                    while (stats.hasNextBucket()) {
                        stats.getNextBucket(bucket)
                        windowTx += bucket.txBytes
                        windowRx += bucket.rxBytes
                    }
                }
            } catch (sec: SecurityException) {
                Log.w(TAG, "Usage access revoked while querying network type=$type", sec)
                return null
            } catch (iae: IllegalArgumentException) {
                Log.v(TAG, "Template unsupported for network type=$type", iae)
            } catch (t: Throwable) {
                Log.e(TAG, "Failed to query stats for network type=$type", t)
            }
        }

        val totalTx = windowTx
        val totalRx = windowRx
        val snapshot = Snapshot(
            txBytes = totalTx,
            rxBytes = totalRx,
            timestamp = now,
            source = Source.NETWORK_STATS,
            samples = (previous?.samples ?: 0) + 1
        )
        return Result(windowTx, windowRx, snapshot)
    }

    companion object {
        private const val TAG = "TrafficUsageProvider"

        fun hasUsageAccess(context: Context): Boolean {
            val usageStatsManager = context.getSystemService(UsageStatsManager::class.java) ?: return false
            val now = System.currentTimeMillis()
            val stats = usageStatsManager.queryUsageStats(
                UsageStatsManager.INTERVAL_DAILY,
                now - 60_000,
                now
            )
            return !stats.isNullOrEmpty()
        }
    }
}
