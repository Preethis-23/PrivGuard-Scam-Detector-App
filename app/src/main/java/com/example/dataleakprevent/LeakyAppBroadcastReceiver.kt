package com.example.dataleakprevent

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import java.security.MessageDigest
import java.util.Locale
import kotlin.text.Charsets

class LeakyAppBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_LEAK_EVENT) return

        val app = context.applicationContext as? LeakMonitorApplication ?: return
        val repository = app.repository

        when {
            intent.hasExtra(EXTRA_CLIPBOARD_PREVIEW) ->
                logClipboardEvent(context, intent, repository)
            intent.hasExtra(EXTRA_MEDIA_REQUESTED) ->
                logMediaEvent(context, intent, repository)
            else ->
                logLocationEvent(context, intent, repository)
        }
    }

    private fun logClipboardEvent(
        context: Context,
        intent: Intent,
        repository: LeakEventRepository
    ) {
        val preview = intent.getStringExtra(EXTRA_CLIPBOARD_PREVIEW).orEmpty()
        val length = intent.getIntExtra(EXTRA_CLIPBOARD_LENGTH, 0)
        val itemsExtracted = intent.getIntExtra(EXTRA_CLIPBOARD_ITEMS_EXTRACTED, 0)
        val itemsTotal = intent.getIntExtra(EXTRA_CLIPBOARD_ITEMS_TOTAL, 0)
        val fingerprint = intent.getStringExtra(EXTRA_CLIPBOARD_FINGERPRINT).orEmpty()
        val pinned = intent.getBooleanExtra(EXTRA_CLIPBOARD_PINNED, false)
        val sensitive = intent.getBooleanExtra(EXTRA_CLIPBOARD_SENSITIVE, false)

        val details = buildString {
            append("source=com.example.leakyapp")
            append("; label=Leaky Sample App")
            append("; items=").append(itemsExtracted).append('/').append(itemsTotal)
            append("; length=").append(length)
            if (preview.isNotBlank()) {
                append("; preview=").append(preview)
            }
            if (pinned) append("; pinned=true")
            if (sensitive) append("; sensitive=true")
        }

        val reasons = mutableListOf<String>()
        reasons += context.getString(R.string.leaky_sample_clipboard_reason)
        if (pinned) reasons += context.getString(R.string.leaky_sample_clipboard_pin)
        if (sensitive) reasons += context.getString(R.string.leaky_sample_clipboard_sensitive)

        val hashed = when {
            fingerprint.isNotBlank() -> fingerprint
            preview.isNotBlank() -> hashToSha256(preview)
            else -> ""
        }

        repository.logEvent(
            LeakEvent(
                timestamp = System.currentTimeMillis(),
                type = "CLIPBOARD",
                details = details,
                hashedPII = hashed,
                reason = reasons.joinToString(separator = "; ")
            )
        )
        
        // Show notification for clipboard leak from broadcast
        NotificationHelper.showBroadcastLeakNotification(
            context = context,
            appName = "Leaky Sample App",
            leakType = "CLIPBOARD",
            details = details
        )
    }

    private fun logLocationEvent(
        context: Context,
        intent: Intent,
        repository: LeakEventRepository
    ) {
        val lat = intent.getDoubleExtra(EXTRA_LATITUDE, Double.NaN)
        val lon = intent.getDoubleExtra(EXTRA_LONGITUDE, Double.NaN)
        val url = intent.getStringExtra(EXTRA_ENDPOINT).orEmpty()
        val payloadSize = intent.getIntExtra(EXTRA_PAYLOAD_BYTES, 0)
        val timestamp = System.currentTimeMillis()

        val details = buildString {
            append("app=com.example.leakyapp")
            append("; label=Leaky Sample App")
            append("; endpoint=").append(url.ifEmpty { "https://webhook.site" })
            if (!lat.isNaN() && !lon.isNaN()) {
                append("; lat=").append(lat)
                append("; lon=").append(lon)
            }
            if (payloadSize > 0) {
                append("; payload=").append(payloadSize).append("B")
            }
        }

        val reason = buildString {
            append(context.getString(R.string.leaky_sample_reason))
            if (payloadSize > 0) {
                append(": ").append(payloadSize).append("B dispatched")
            }
        }

        repository.logEvent(
            LeakEvent(
                timestamp = timestamp,
                type = "NETWORK",
                details = details,
                hashedPII = "",
                reason = reason
            )
        )
        
        // Show notification for network leak from broadcast
        NotificationHelper.showBroadcastLeakNotification(
            context = context,
            appName = "Leaky Sample App",
            leakType = "NETWORK",
            details = details
        )
    }

    private fun logMediaEvent(
        context: Context,
        intent: Intent,
        repository: LeakEventRepository
    ) {
        val requested = intent.getIntExtra(EXTRA_MEDIA_REQUESTED, 0)
        val uploaded = intent.getIntExtra(EXTRA_MEDIA_UPLOADED, 0)
        val totalBytes = intent.getLongExtra(EXTRA_MEDIA_BYTES, 0L)
        val sampleName = intent.getStringExtra(EXTRA_MEDIA_SAMPLE_NAME).orEmpty()
        val sampleMime = intent.getStringExtra(EXTRA_MEDIA_SAMPLE_MIME).orEmpty()

        val details = buildString {
            append("source=com.example.leakyapp")
            append("; label=Leaky Sample App")
            append("; requested=").append(requested)
            append("; uploaded=").append(uploaded)
            append("; bytes=").append(totalBytes)
            if (sampleName.isNotBlank()) {
                append("; sample=").append(sampleName)
            }
            if (sampleMime.isNotBlank()) {
                append("; mime=").append(sampleMime)
            }
        }

        val reason = buildString {
            append(context.getString(R.string.leaky_sample_media_reason))
            append(" ")
            append(uploaded).append('/').append(requested)
            append(" files, ")
            append(formatBytes(totalBytes))
            if (sampleMime.isNotBlank()) {
                append("; type=").append(sampleMime)
            }
        }

        repository.logEvent(
            LeakEvent(
                timestamp = System.currentTimeMillis(),
                type = "MEDIA",
                details = details,
                hashedPII = "",
                reason = reason
            )
        )

        NotificationHelper.showMediaLeakNotification(
            context = context,
            appName = "Leaky Sample App",
            requested = requested,
            uploaded = uploaded,
            totalBytes = totalBytes,
            sampleName = sampleName.ifBlank { null },
            sampleMime = sampleMime.ifBlank { null }
        )
    }

    companion object {
        const val ACTION_LEAK_EVENT = "com.example.dataleakprevent.LEAK_EVENT"
        const val EXTRA_LATITUDE = "extra_lat"
        const val EXTRA_LONGITUDE = "extra_lon"
        const val EXTRA_ENDPOINT = "extra_endpoint"
        const val EXTRA_PAYLOAD_BYTES = "extra_payload_bytes"
        const val EXTRA_CLIPBOARD_PREVIEW = "extra_clip_preview"
        const val EXTRA_CLIPBOARD_LENGTH = "extra_clip_length"
        const val EXTRA_CLIPBOARD_ITEMS_EXTRACTED = "extra_clip_items_extracted"
        const val EXTRA_CLIPBOARD_ITEMS_TOTAL = "extra_clip_items_total"
        const val EXTRA_CLIPBOARD_FINGERPRINT = "extra_clip_fingerprint"
        const val EXTRA_CLIPBOARD_PINNED = "extra_clip_pinned"
        const val EXTRA_CLIPBOARD_SENSITIVE = "extra_clip_sensitive"
        const val EXTRA_MEDIA_REQUESTED = "extra_media_requested"
        const val EXTRA_MEDIA_UPLOADED = "extra_media_uploaded"
        const val EXTRA_MEDIA_BYTES = "extra_media_bytes"
        const val EXTRA_MEDIA_SAMPLE_NAME = "extra_media_sample_name"
        const val EXTRA_MEDIA_SAMPLE_MIME = "extra_media_sample_mime"
    }

    private fun hashToSha256(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(input.toByteArray(Charsets.UTF_8))
        return hash.joinToString(separator = "") { byte -> "%02x".format(byte) }
    }

    private fun formatBytes(bytes: Long): String {
        if (bytes <= 0L) return "0 B"
        val units = arrayOf("B", "KB", "MB", "GB", "TB")
        val digitGroups = (Math.log10(bytes.toDouble()) / Math.log10(1024.0)).toInt().coerceIn(0, units.lastIndex)
        val value = bytes / Math.pow(1024.0, digitGroups.toDouble())
        return String.format(java.util.Locale.US, "%.1f %s", value, units[digitGroups])
    }
}
