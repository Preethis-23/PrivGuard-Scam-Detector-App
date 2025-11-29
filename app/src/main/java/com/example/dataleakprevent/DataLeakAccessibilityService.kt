package com.example.dataleakprevent

import android.accessibilityservice.AccessibilityService
import android.content.ClipData
import android.content.ClipDescription
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.Bundle
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.widget.Toast
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import java.security.MessageDigest
import kotlin.jvm.Volatile

class DataLeakAccessibilityService : AccessibilityService() {

    companion object {
        private const val TAG = "DataLeakAccService"
        private const val MIN_TEXT_LENGTH = 6
        private const val MAX_PREVIEW_CHARS = 80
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
    @Volatile
    private var lastSourcePackage: String? = null
    private val emailRegex = Regex("[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+")
    private val phoneRegex = Regex("(?:\\+?\\d[\\d -]{7,}\\d)")
    private val creditCardRegex = Regex("\\b\\d{4}(?:[ -]?\\d{4}){3}\\b")
    private val idTokenRegex = Regex("\\b[A-Za-z0-9]{16,}\\b")

    override fun onCreate() {
        super.onCreate()
        clipboardManager.addPrimaryClipChangedListener(clipboardListener)
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED ||
            event?.eventType == AccessibilityEvent.TYPE_VIEW_FOCUSED) {
            event.packageName?.toString()?.let { capturedPackage ->
                lastSourcePackage = capturedPackage
            }
            handleClipboardChange()
        }
    }

    private fun handleClipboardChange() {
    val clip = clipboardManager.primaryClip
    val description = clipboardManager.primaryClipDescription
    val extrasBundle = description?.extras?.let { Bundle(it) }

        val extractedItems = mutableListOf<String>()
        val clipItemCount = clip?.itemCount ?: 0
        if (clip != null) {
            for (index in 0 until clipItemCount) {
                val candidate = clip.getItemAt(index)
                val text = candidate.text?.toString()?.takeIf { it.isNotBlank() }
                    ?: candidate.coerceToText(this)?.toString()
                extractedItems.addIfUnique(text)
            }
        }

    val extrasTexts = extractTextFromExtras(extrasBundle)
        extrasTexts.forEach { extractedItems.addIfUnique(it) }

        if (extractedItems.isEmpty()) {
            Log.v(TAG, "Clipboard change detected but contained no readable text")
            return
        }

        val aggregated = extractedItems.joinToString(separator = "\n").trim()
        if (aggregated.length < MIN_TEXT_LENGTH) {
            Log.v(TAG, "Ignoring short clipboard text (${aggregated.length} chars)")
            return
        }

        val hashedText = hashToSha256(aggregated)
        if (hashedText == lastLoggedHash) {
            Log.v(TAG, "Clipboard hash matches last logged entry; skipping duplicate")
            return
        }
        lastLoggedHash = hashedText

    val extras = extrasBundle
        val isSensitive = when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ->
                extras?.getBoolean(ClipDescription.EXTRA_IS_SENSITIVE, false) ?: false
            extras?.containsKey("android.content.extra.IS_SENSITIVE") == true ->
                extras.getBoolean("android.content.extra.IS_SENSITIVE")
            else -> false
        }
        val isPersisted = extras?.let { bundle ->
            when {
                bundle.containsKey("android.content.extra.IS_PERSISTED") ->
                    bundle.getBoolean("android.content.extra.IS_PERSISTED")
                bundle.containsKey("android.content.extra.IS_PERSISTENT") ->
                    bundle.getBoolean("android.content.extra.IS_PERSISTENT")
                else -> false
            }
        } ?: false

        val reasons = buildReasonList(aggregated)
        if (extractedItems.size > 1) reasons += "Multiple clipboard entries"
        if (isPersisted) reasons += "Pinned clipboard item"
        if (isSensitive) reasons += "System-marked sensitive"
        if (reasons.isEmpty()) reasons += "Clipboard text captured"
        val reason = reasons.joinToString(separator = ", ")

        val preview = extractedItems.joinToString(separator = " | ") { entry ->
            entry.take(MAX_PREVIEW_CHARS).replace("\n", " ")
        }
        val sanitizedPreview = sanitizeDetailValue(preview)

        val label = description?.label?.toString()?.takeIf { it.isNotBlank() }
        val sourcePackage = lastSourcePackage
            ?: label?.takeIf { it.contains('.') }
            ?: "unknown"

        val totalItems = if (clipItemCount > 0) clipItemCount else extractedItems.size

        val sanitizedSource = sanitizeDetailValue(sourcePackage).ifBlank { "unknown" }
        val sanitizedLabel = label?.let { sanitizeDetailValue(it) }?.takeIf { it.isNotBlank() }
        val previewForDetails = sanitizedPreview.ifBlank { "n/a" }

        val details = buildString {
            append("source=").append(sanitizedSource)
            sanitizedLabel?.let {
                append("; label=")
                append(it)
            }
            append("; items=")
            append(extractedItems.size)
            append('/')
            append(totalItems)
            append("; length=")
            append(aggregated.length)
            append("; preview=")
            append(previewForDetails)
            if (isPersisted) append("; pinned=true")
            if (isSensitive) append("; sensitive=true")
            if (clip == null) append("; extrasOnly=true")
        }

        val event = LeakEvent(
            timestamp = System.currentTimeMillis(),
            type = "CLIPBOARD",
            details = details,
            hashedPII = hashedText,
            reason = reason
        )

        serviceScope.launch {
            try {
                leakEventDao.insert(event)
                
                // Show notification for clipboard leak
                val appName = getAppName(sanitizedSource)
                NotificationHelper.showClipboardLeakNotification(
                    context = this@DataLeakAccessibilityService,
                    appName = appName,
                    appPackage = sanitizedSource,
                    preview = sanitizedPreview,
                    hasSensitiveData = isSensitive || reasons.any { 
                        it.contains("email", ignoreCase = true) ||
                        it.contains("phone", ignoreCase = true) ||
                        it.contains("credit", ignoreCase = true) ||
                        it.contains("token", ignoreCase = true)
                    }
                )
            } catch (t: Throwable) {
                Log.e(TAG, "Failed to persist clipboard leak event", t)
            }
        }

        mainHandler.post {
            val toastPreview = sanitizedPreview.take(60).ifBlank { reason }
            Toast.makeText(
                this,
                getString(R.string.clipboard_toast, toastPreview),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onInterrupt() {
        // Required override
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
    }

    override fun onDestroy() {
        clipboardManager.removePrimaryClipChangedListener(clipboardListener)
        serviceScope.cancel()
        super.onDestroy()
    }

    private fun buildReasonList(text: String): MutableList<String> {
        val reasons = mutableListOf<String>()
        if (emailRegex.containsMatchIn(text)) reasons += "Email address"
        if (phoneRegex.containsMatchIn(text)) reasons += "Phone number"
        if (creditCardRegex.containsMatchIn(text)) reasons += "Card number"
        if (idTokenRegex.containsMatchIn(text)) reasons += "Token"
        if (text.length > 48) reasons += "Large clipboard content"
        return reasons
    }

    private fun sanitizeDetailValue(value: String?): String {
        if (value.isNullOrBlank()) return ""
        return value
            .replace("\n", " ")
            .replace(";", " ")
            .replace(",", " ")
            .trim()
    }

    private fun MutableList<String>.addIfUnique(candidate: String?) {
        val cleaned = candidate?.trim()
        if (!cleaned.isNullOrEmpty() && !contains(cleaned)) {
            add(cleaned)
        }
    }

    private fun extractTextFromExtras(bundle: Bundle?): List<String> {
        if (bundle == null) return emptyList()
        val results = mutableListOf<String>()

        fun collect(value: Any?) {
            when (value) {
                is CharSequence -> results.addIfUnique(value.toString())
                is ClipData.Item -> results.addIfUnique(value.coerceToText(this@DataLeakAccessibilityService)?.toString())
                is ClipData -> {
                    for (i in 0 until value.itemCount) {
                        collect(value.getItemAt(i))
                    }
                }
                is Array<*> -> value.forEach { collect(it) }
                is Iterable<*> -> value.forEach { collect(it) }
            }
        }

        bundle.keySet().forEach { key -> collect(bundle.get(key)) }
        return results
    }

    private fun hashToSha256(value: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(value.toByteArray(Charsets.UTF_8))
        return hash.joinToString(separator = "") { byte -> "%02x".format(byte) }
    }
    
    private fun getAppName(packageName: String): String {
        return try {
            val pm = packageManager
            val appInfo = pm.getApplicationInfo(packageName, 0)
            pm.getApplicationLabel(appInfo).toString()
        } catch (e: Exception) {
            packageName
        }
    }
}
