package com.example.dataleakprevent

import android.accessibilityservice.AccessibilityService
import android.content.ClipboardManager
import android.content.Context
import android.content.ClipDescription
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.widget.Toast
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import java.security.MessageDigest

class DataLeakAccessibilityService : AccessibilityService() {

    companion object {
        private const val TAG = "DataLeakAccService"
        private const val MIN_TEXT_LENGTH = 6
    }

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val mainHandler = Handler(Looper.getMainLooper())
    private val clipboardManager by lazy {
        getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    }
    private val database by lazy { AppDatabase.getDatabase(applicationContext) }
    private val leakEventDao by lazy { database.leakEventDao() }
    private val clipboardListener = ClipboardManager.OnPrimaryClipChangedListener {
        handleClipboardChange()
    }
    private var lastLoggedHash: String? = null
    private val emailRegex = Regex("[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+")
    private val phoneRegex = Regex("(?:\\+?\\d[\\d -]{7,}\\d)")
    private val creditCardRegex = Regex("\\b\\d{4}(?:[ -]?\\d{4}){3}\\b")
    private val idTokenRegex = Regex("\\b[A-Za-z0-9]{16,}\\b")

    override fun onCreate() {
        super.onCreate()
        clipboardManager.addPrimaryClipChangedListener(clipboardListener)
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Monitor for text changes or focus events (simplified)
        if (event?.eventType == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED ||
            event?.eventType == AccessibilityEvent.TYPE_VIEW_FOCUSED) {
            handleClipboardChange()
        }
    }

    private fun handleClipboardChange() {
        val clip = clipboardManager.primaryClip ?: return
        if (clip.itemCount == 0) return

        val description = clipboardManager.primaryClipDescription
        val isTextClip = description?.let {
            it.hasMimeType(ClipDescription.MIMETYPE_TEXT_PLAIN) ||
                it.hasMimeType(ClipDescription.MIMETYPE_TEXT_HTML)
        } ?: true

        if (!isTextClip) return

        val rawText = clip.getItemAt(0).coerceToText(this)?.toString()?.trim().orEmpty()
        if (rawText.length < MIN_TEXT_LENGTH) return

        val reason = buildReason(rawText) ?: return
        val hashedText = hashToSha256(rawText)

        if (hashedText == lastLoggedHash) return
        lastLoggedHash = hashedText

        val event = LeakEvent(
            timestamp = System.currentTimeMillis(),
            type = "CLIPBOARD",
            details = "Length=${rawText.length}",
            hashedPII = hashedText,
            reason = reason
        )

        serviceScope.launch {
            try {
                leakEventDao.insert(event)
            } catch (t: Throwable) {
                Log.e(TAG, "Failed to persist clipboard leak event", t)
            }
        }

        mainHandler.post {
            Toast.makeText(
                this,
                "Clipboard may contain sensitive info. Logged securely.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onInterrupt() {
        // Required override
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        // Configure service info in manifest or here
    }

    override fun onDestroy() {
        clipboardManager.removePrimaryClipChangedListener(clipboardListener)
        serviceScope.cancel()
        super.onDestroy()
    }

    private fun buildReason(text: String): String? {
        val reasons = mutableListOf<String>()
        if (emailRegex.containsMatchIn(text)) reasons += "Email address"
        if (phoneRegex.containsMatchIn(text)) reasons += "Phone number"
        if (creditCardRegex.containsMatchIn(text)) reasons += "Card number"
        if (idTokenRegex.containsMatchIn(text)) reasons += "Token"
        if (text.length > 48) reasons += "Large clipboard content"

        return if (reasons.isEmpty()) null else reasons.joinToString(separator = ", ")
    }

    private fun hashToSha256(value: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(value.toByteArray(Charsets.UTF_8))
        return hash.joinToString(separator = "") { byte ->
            "%02x".format(byte)
        }
    }
}