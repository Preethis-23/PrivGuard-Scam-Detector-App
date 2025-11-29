package com.example.dataleakprevent

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import java.util.Locale

/**
 * Centralized notification management for data leak alerts.
 * Provides professional, styled notifications when leaks are detected.
 */
object NotificationHelper {

    private const val CHANNEL_ID = "leak_alerts"
    private const val CHANNEL_NAME = "Leak Detection Alerts"
    private const val CHANNEL_DESCRIPTION = "Notifications when potential data leaks are detected"
    
    // Notification IDs - using different IDs allows multiple notifications to stack
    private var notificationIdCounter = 1000
    
    /**
     * Initialize notification channels (required for Android 8.0+)
     */
    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, importance).apply {
                description = CHANNEL_DESCRIPTION
                enableVibration(true)
                enableLights(true)
            }
            
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    /**
     * Show a notification when a clipboard leak is detected.
     */
    fun showClipboardLeakNotification(
        context: Context,
        appName: String,
        appPackage: String,
        preview: String,
        hasSensitiveData: Boolean
    ) {
        val title = "⚠️ Clipboard Data Leak Detected"
        val message = if (hasSensitiveData) {
            "$appName accessed sensitive clipboard data"
        } else {
            "$appName accessed clipboard data"
        }
        
        val expandedText = buildString {
            append("App: $appName\n")
            append("Package: $appPackage\n")
            if (preview.isNotBlank()) {
                append("Preview: ${preview.take(100)}")
                if (preview.length > 100) append("...")
            }
        }
        
        showNotification(
            context = context,
            title = title,
            message = message,
            expandedText = expandedText,
            priority = if (hasSensitiveData) NotificationCompat.PRIORITY_HIGH else NotificationCompat.PRIORITY_DEFAULT
        )
    }
    
    /**
     * Show a notification when a network leak is detected.
     */
    fun showNetworkLeakNotification(
        context: Context,
        appName: String,
        appPackage: String,
        bytesTransmitted: Long,
        endpoint: String?
    ) {
        val title = "🌐 Network Data Transmission Detected"
        val message = "$appName transmitted data over the network"
        
        val expandedText = buildString {
            append("App: $appName\n")
            append("Package: $appPackage\n")
            append("Data sent: ${formatBytes(bytesTransmitted)}")
            if (!endpoint.isNullOrBlank()) {
                append("\nEndpoint: $endpoint")
            }
        }
        
        showNotification(
            context = context,
            title = title,
            message = message,
            expandedText = expandedText,
            priority = NotificationCompat.PRIORITY_DEFAULT
        )
    }
    
    /**
     * Show a notification when a broadcast leak event is received.
     */
    fun showBroadcastLeakNotification(
        context: Context,
        appName: String,
        leakType: String,
        details: String
    ) {
        val title = when (leakType.uppercase()) {
            "CLIPBOARD" -> "📋 Clipboard Leak (Broadcast)"
            "NETWORK" -> "🌐 Network Leak (Broadcast)"
            else -> "⚠️ Data Leak Detected"
        }
        val message = "$appName reported a $leakType leak"
        
        showNotification(
            context = context,
            title = title,
            message = message,
            expandedText = details,
            priority = NotificationCompat.PRIORITY_DEFAULT
        )
    }
    
    fun showMediaLeakNotification(
        context: Context,
        appName: String,
        requested: Int,
        uploaded: Int,
        totalBytes: Long,
        sampleName: String?,
        sampleMime: String?
    ) {
        val title = "🖼️ Media Exfiltration Detected"
        val message = "$appName uploaded $uploaded/$requested media files"

        val expandedText = buildString {
            append("App: $appName\n")
            append("Uploaded: $uploaded / $requested\n")
            append("Size: ${formatBytes(totalBytes)}")
            sampleName?.takeIf { it.isNotBlank() }?.let {
                append("\nSample file: $it")
            }
            sampleMime?.takeIf { it.isNotBlank() }?.let {
                append("\nType: $it")
            }
        }

        showNotification(
            context = context,
            title = title,
            message = message,
            expandedText = expandedText,
            priority = NotificationCompat.PRIORITY_HIGH
        )
    }

    /**
     * Core notification builder and display logic.
     */
    private fun showNotification(
        context: Context,
        title: String,
        message: String,
        expandedText: String,
        priority: Int
    ) {
        // Create intent to open MainActivity when notification is tapped
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        
        val pendingIntentFlags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        } else {
            PendingIntent.FLAG_UPDATE_CURRENT
        }
        
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            pendingIntentFlags
        )
        
        // Build notification with Material Design styling
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification) // Will create this icon
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(expandedText)
            )
            .setPriority(priority)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true) // Dismiss when tapped
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .build()
        
        // Show notification
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            // Android 13+ requires runtime permission
            if (context.checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) 
                == PackageManager.PERMISSION_GRANTED) {
                NotificationManagerCompat.from(context).notify(getNextNotificationId(), notification)
            }
        } else {
            // Pre-Android 13
            NotificationManagerCompat.from(context).notify(getNextNotificationId(), notification)
        }
    }
    
    /**
     * Format bytes to human-readable string (e.g., "1.5 KB", "2.3 MB")
     */
    private fun formatBytes(bytes: Long): String {
        return when {
            bytes < 1024 -> "$bytes B"
            bytes < 1024 * 1024 -> String.format("%.1f KB", bytes / 1024.0)
            bytes < 1024 * 1024 * 1024 -> String.format("%.1f MB", bytes / (1024.0 * 1024))
            else -> String.format("%.1f GB", bytes / (1024.0 * 1024 * 1024))
        }
    }
    
    /**
     * Generate unique notification ID to allow stacking
     */
    private fun getNextNotificationId(): Int {
        return notificationIdCounter++
    }
}
