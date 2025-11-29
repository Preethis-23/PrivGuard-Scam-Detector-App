package com.example.dataleakprevent

import android.Manifest
import android.accessibilityservice.AccessibilityServiceInfo
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.net.VpnService
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.view.accessibility.AccessibilityManager
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.dataleakprevent.TrafficUsageProvider
import com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary
import com.example.dataleakprevent.databinding.ActivityMainBinding
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val summaryAdapter by lazy { AppLeakSummaryAdapter(packageManager, ::onSummaryClicked) }
    private val displayDateFormatter = SimpleDateFormat("MMM dd, yyyy HH:mm:ss", Locale.getDefault())
    private val generatedDateFormatter = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
    private var pendingNetworkMonitorStart = false

    private val vpnConsentLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            startLeakMonitor()
        } else {
            Toast.makeText(this, R.string.vpn_consent_denied, Toast.LENGTH_SHORT).show()
            binding.switchNetworkMonitor.isChecked = false
        }
    }

    private val viewModel: LeakMonitorViewModel by viewModels {
        val app = application as LeakMonitorApplication
        LeakMonitorViewModel.Factory(app.repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerEvents.apply {
            adapter = summaryAdapter
            layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this@MainActivity)
        }

        binding.switchClipboardMonitor.isChecked = isAccessibilityEnabled()
        binding.switchClipboardMonitor.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                requestAccessibilityConsent()
            } else {
                openAccessibilitySettings()
                binding.switchClipboardMonitor.isChecked = isAccessibilityEnabled()
            }
        }

        binding.switchNetworkMonitor.isChecked = isVpnServiceRunning()
        binding.switchNetworkMonitor.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                if (ensureUsageAccessPermission()) {
                    pendingNetworkMonitorStart = false
                    requestVpnConsent()
                }
            } else {
                pendingNetworkMonitorStart = false
                stopLeakMonitor()
            }
        }

        binding.btnRefresh.setOnClickListener {
            renderUiState(viewModel.uiState.value)
            Toast.makeText(this, R.string.refresh_toast, Toast.LENGTH_SHORT).show()
        }

        binding.btnExport.setOnClickListener {
            exportLogsAsPdf()
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collectLatest { state ->
                    renderUiState(state)
                }
            }
        }

        requestNotificationPermissionIfNeeded()
    }

    private fun renderUiState(state: LeakMonitorViewModel.UiState) {
        summaryAdapter.submitList(state.appSummaries)
        val isEmpty = state.appSummaries.isEmpty()
        binding.emptyState.root.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.recyclerEvents.visibility = if (isEmpty) View.GONE else View.VISIBLE
        binding.txtSummaryHeading.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }

    private fun requestAccessibilityConsent() {
        if (isAccessibilityEnabled()) return

        AlertDialog.Builder(this)
            .setTitle(R.string.accessibility_title)
            .setMessage(R.string.accessibility_message)
            .setPositiveButton(R.string.enable) { _, _ ->
                openAccessibilitySettings()
            }
            .setNegativeButton(android.R.string.cancel) { dialog, _ ->
                dialog.dismiss()
                binding.switchClipboardMonitor.isChecked = false
            }
            .show()
    }

    private fun openAccessibilitySettings() {
        val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        startActivity(intent)
    }

    private fun isAccessibilityEnabled(): Boolean {
        val am = getSystemService(Context.ACCESSIBILITY_SERVICE) as AccessibilityManager
        val enabledServices = am.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK)
        return enabledServices.any { it.resolveInfo.serviceInfo.packageName == packageName }
    }

    private fun requestVpnConsent() {
        val intent = VpnService.prepare(this)
        if (intent != null) {
            vpnConsentLauncher.launch(intent)
        } else {
            startLeakMonitor()
        }
    }

    private fun startLeakMonitor() {
        ContextCompat.startForegroundService(
            this,
            Intent(this, DataLeakVpnService::class.java)
        )
        binding.switchNetworkMonitor.isChecked = true
        Toast.makeText(this, R.string.vpn_consent_granted, Toast.LENGTH_SHORT).show()
    }

    private fun stopLeakMonitor() {
        stopService(Intent(this, DataLeakVpnService::class.java))
        binding.switchNetworkMonitor.isChecked = false
    }

    private fun isVpnServiceRunning(): Boolean = false // Simplified placeholder; replace with ForegroundService check if needed.

    private fun onSummaryClicked(summary: AppLeakSummary) {
        showLeakDetailsDialog(summary)
    }

    private fun showLeakDetailsDialog(summary: AppLeakSummary) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_leak_details, null)
        
        // Set app icon
        val imgIcon = dialogView.findViewById<android.widget.ImageView>(R.id.img_dialog_icon)
        val packageName = summary.packageName
        if (!packageName.isNullOrBlank()) {
            try {
                imgIcon.setImageDrawable(packageManager.getApplicationIcon(packageName))
            } catch (_: Exception) {
                imgIcon.setImageResource(R.drawable.ic_security)
            }
        }

        // Set app name and package
        dialogView.findViewById<android.widget.TextView>(R.id.txt_dialog_app_name).text = 
            resolvePackageLabel(summary.packageName, summary.labelHint)
        dialogView.findViewById<android.widget.TextView>(R.id.txt_dialog_package).text = 
            summary.packageName ?: "Unknown package"

        // Set summary
        val typeLabel = formatEventTypes(summary)
        dialogView.findViewById<android.widget.TextView>(R.id.txt_dialog_summary).text = 
            getString(R.string.leak_summary_count_format, summary.leakCount, typeLabel)

        // Set reasons
        val reasonsText = summary.leakReasons.joinToString(separator = " • ").ifBlank {
            getString(R.string.leak_summary_generic_reason)
        }
        dialogView.findViewById<android.widget.TextView>(R.id.txt_dialog_reasons).text = reasonsText

        // Populate events
        val eventsContainer = dialogView.findViewById<android.widget.LinearLayout>(R.id.layout_events_container)
        val events = summary.recentEvents.sortedByDescending { it.timestamp }
        
        events.forEach { event ->
            val eventView = layoutInflater.inflate(R.layout.item_event_detail, eventsContainer, false)
            
            eventView.findViewById<android.widget.TextView>(R.id.txt_event_type).text = event.type
            eventView.findViewById<android.widget.TextView>(R.id.txt_event_timestamp).text = 
                displayDateFormatter.format(Date(event.timestamp))
            
            val reasonView = eventView.findViewById<android.widget.TextView>(R.id.txt_event_reason)
            if (event.reason.isNotBlank()) {
                reasonView.text = event.reason
                reasonView.visibility = View.VISIBLE
            } else {
                reasonView.visibility = View.GONE
            }
            
            val formattedDetails = formatEventDetails(event.details)
            eventView.findViewById<android.widget.TextView>(R.id.txt_event_details).text = formattedDetails
            
            val fingerprintView = eventView.findViewById<android.widget.TextView>(R.id.txt_event_fingerprint)
            if (event.hashedPII.isNotBlank()) {
                fingerprintView.text = "Fingerprint: ${event.hashedPII}"
                fingerprintView.visibility = View.VISIBLE
            } else {
                fingerprintView.visibility = View.GONE
            }
            
            eventsContainer.addView(eventView)
        }

        // Show more events indicator
        val remaining = summary.leakCount - events.size
        if (remaining > 0) {
            val moreEventsView = dialogView.findViewById<android.widget.TextView>(R.id.txt_more_events)
            moreEventsView.text = getString(R.string.leak_summary_more_events, remaining)
            moreEventsView.visibility = View.VISIBLE
        }

        AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton(android.R.string.ok, null)
            .show()
    }

    private fun formatEventDetails(details: String): String {
        val parts = details.split(';')
            .mapNotNull { part ->
                val trimmed = part.trim()
                if (trimmed.isEmpty()) null else trimmed
            }
        if (parts.isEmpty()) {
            return getString(R.string.leak_details_no_metadata)
        }
        return parts.joinToString(separator = "\n") { entry ->
            val tokens = entry.split('=', limit = 2)
            if (tokens.size == 2) {
                val label = tokens[0].trim()
                    .replace('_', ' ')
                    .replaceFirstChar { char -> char.titlecase(Locale.getDefault()) }
                val value = tokens[1].trim()
                "$label: $value"
            } else {
                entry
            }
        }
    }

    private fun formatEventTypes(summary: AppLeakSummary): String {
        return summary.eventTypes.joinToString(separator = " • ") { type ->
            type.lowercase(Locale.getDefault()).replaceFirstChar { char ->
                char.titlecase(Locale.getDefault())
            }
        }.ifBlank { summary.labelHint.ifBlank { getString(R.string.leak_summary_unknown_app) } }
    }

    private fun exportLogsAsPdf() {
        lifecycleScope.launch {
            val events = viewModel.getEventsForExport()
            if (events.isEmpty()) {
                Toast.makeText(this@MainActivity, R.string.no_logs_to_export, Toast.LENGTH_SHORT).show()
                return@launch
            }

            val pdfFile = withContext(Dispatchers.IO) { createPdfReport(events) }
            if (pdfFile == null) {
                Toast.makeText(this@MainActivity, R.string.export_pdf_failed, Toast.LENGTH_SHORT).show()
                return@launch
            }
            sharePdf(pdfFile)
        }
    }

    private fun createPdfReport(events: List<LeakEvent>): File? {
        if (events.isEmpty()) return null

        return runCatching {
            val sorted = events.sortedByDescending { it.timestamp }
            val document = PdfDocument()

            // Paint styles
            val titlePaint = Paint().apply {
                textSize = 22f
                isFakeBoldText = true
                isAntiAlias = true
                color = android.graphics.Color.parseColor("#1E88E5")
            }
            val headingPaint = Paint().apply {
                textSize = 16f
                isFakeBoldText = true
                isAntiAlias = true
                color = android.graphics.Color.parseColor("#1A1A1A")
            }
            val subheadingPaint = Paint().apply {
                textSize = 14f
                isFakeBoldText = true
                isAntiAlias = true
                color = android.graphics.Color.parseColor("#1E88E5")
            }
            val bodyPaint = Paint().apply {
                textSize = 11f
                isAntiAlias = true
                color = android.graphics.Color.parseColor("#1A1A1A")
            }
            val metaPaint = Paint().apply {
                textSize = 9f
                isAntiAlias = true
                color = android.graphics.Color.parseColor("#9E9E9E")
            }
            val labelPaint = Paint().apply {
                textSize = 10f
                isFakeBoldText = true
                isAntiAlias = true
                color = android.graphics.Color.parseColor("#616161")
            }

            val maxWidth = (PDF_PAGE_WIDTH - 2 * PDF_MARGIN).toFloat()
            var pageNumber = 1
            var page = document.startPage(PdfDocument.PageInfo.Builder(PDF_PAGE_WIDTH, PDF_PAGE_HEIGHT, pageNumber).create())
            var canvas = page.canvas
            var cursorY = PDF_MARGIN.toFloat()

            fun ensureSpace(lineHeight: Float) {
                if (cursorY + lineHeight > PDF_PAGE_HEIGHT - PDF_MARGIN) {
                    document.finishPage(page)
                    pageNumber += 1
                    page = document.startPage(PdfDocument.PageInfo.Builder(PDF_PAGE_WIDTH, PDF_PAGE_HEIGHT, pageNumber).create())
                    canvas = page.canvas
                    cursorY = PDF_MARGIN.toFloat()
                }
            }

            fun drawDivider() {
                ensureSpace(10f)
                val dividerPaint = Paint().apply {
                    color = android.graphics.Color.parseColor("#E0E0E0")
                    strokeWidth = 1f
                }
                canvas.drawLine(
                    PDF_MARGIN.toFloat(),
                    cursorY,
                    (PDF_PAGE_WIDTH - PDF_MARGIN).toFloat(),
                    cursorY,
                    dividerPaint
                )
                cursorY += 10f
            }

            // Header
            cursorY += 20f
            canvas.drawText(getString(R.string.app_name), PDF_MARGIN.toFloat(), cursorY, titlePaint)
            cursorY += 8f
            
            // Underline for title
            val underlinePaint = Paint().apply {
                color = android.graphics.Color.parseColor("#1E88E5")
                strokeWidth = 3f
            }
            canvas.drawLine(
                PDF_MARGIN.toFloat(),
                cursorY,
                PDF_MARGIN + 60f,
                cursorY,
                underlinePaint
            )
            cursorY += 20f
            
            canvas.drawText("Generated: ${generatedDateFormatter.format(Date())}", PDF_MARGIN.toFloat(), cursorY, metaPaint)
            cursorY += 14f
            canvas.drawText("Total Events: ${sorted.size}", PDF_MARGIN.toFloat(), cursorY, metaPaint)
            cursorY += 8f
            
            drawDivider()
            cursorY += 10f

            // Group events by app
            val eventsByApp = sorted.groupBy { event ->
                event.extractValue("app") ?: event.extractValue("source") ?: "Unknown"
            }

            eventsByApp.forEach { (packageName, appEvents) ->
                ensureSpace(60f)
                
                // App header
                val appLabel = if (packageName != "Unknown") {
                    resolvePackageLabel(packageName, packageName)
                } else {
                    "Unknown Source"
                }
                
                canvas.drawText("📱 $appLabel", PDF_MARGIN.toFloat(), cursorY, headingPaint)
                cursorY += 18f
                
                canvas.drawText(packageName, PDF_MARGIN.toFloat(), cursorY, metaPaint)
                cursorY += 16f
                
                canvas.drawText("${appEvents.size} event${if (appEvents.size > 1) "s" else ""}", PDF_MARGIN.toFloat(), cursorY, labelPaint)
                cursorY += 20f

                // Events for this app
                appEvents.forEachIndexed { index, event ->
                    ensureSpace(50f)
                    
                    // Event card background (light gray box)
                    val cardPaint = Paint().apply {
                        color = android.graphics.Color.parseColor("#F5F7FA")
                        style = Paint.Style.FILL
                    }
                    val cardHeight = calculateEventHeight(event, bodyPaint, maxWidth - 40f)
                    canvas.drawRect(
                        PDF_MARGIN.toFloat(),
                        cursorY - 8f,
                        (PDF_PAGE_WIDTH - PDF_MARGIN).toFloat(),
                        cursorY + cardHeight,
                        cardPaint
                    )
                    
                    // Event number and type
                    cursorY += 4f
                    val eventHeader = "${index + 1}. ${event.type}"
                    canvas.drawText(eventHeader, (PDF_MARGIN + 12).toFloat(), cursorY, subheadingPaint)
                    
                    val timestamp = displayDateFormatter.format(Date(event.timestamp))
                    val timestampWidth = metaPaint.measureText(timestamp)
                    canvas.drawText(
                        timestamp,
                        (PDF_PAGE_WIDTH - PDF_MARGIN - timestampWidth - 12).toFloat(),
                        cursorY,
                        metaPaint
                    )
                    cursorY += 18f

                    // Reason
                    if (event.reason.isNotBlank()) {
                        canvas.drawText("Reason:", (PDF_MARGIN + 12).toFloat(), cursorY, labelPaint)
                        cursorY += 14f
                        
                        wrapParagraph(bodyPaint, event.reason, maxWidth - 40f).forEach { line ->
                            ensureSpace(LINE_HEIGHT)
                            canvas.drawText(line, (PDF_MARGIN + 16).toFloat(), cursorY, bodyPaint)
                            cursorY += LINE_HEIGHT
                        }
                        cursorY += 6f
                    }

                    val formattedDetails = formatEventDetails(event.details)

                    // Details
                    canvas.drawText("Details:", (PDF_MARGIN + 12).toFloat(), cursorY, labelPaint)
                    cursorY += 14f
                    
                    wrapParagraph(bodyPaint, formattedDetails, maxWidth - 40f).forEach { line ->
                        ensureSpace(LINE_HEIGHT)
                        canvas.drawText(line, (PDF_MARGIN + 16).toFloat(), cursorY, bodyPaint)
                        cursorY += LINE_HEIGHT
                    }

                    // Fingerprint
                    if (event.hashedPII.isNotBlank()) {
                        cursorY += 6f
                        canvas.drawText("Fingerprint:", (PDF_MARGIN + 12).toFloat(), cursorY, labelPaint)
                        cursorY += 14f
                        
                        wrapParagraph(metaPaint, event.hashedPII, maxWidth - 40f).forEach { line ->
                            ensureSpace(LINE_HEIGHT)
                            canvas.drawText(line, (PDF_MARGIN + 16).toFloat(), cursorY, metaPaint)
                            cursorY += LINE_HEIGHT
                        }
                    }

                    cursorY += 20f
                }
                
                // Separator between apps
                cursorY += 10f
                drawDivider()
                cursorY += 10f
            }

            document.finishPage(page)

            val directory = File(cacheDir, "leak_reports").apply { if (!exists()) mkdirs() }
            val file = File(directory, "LeakReport_${System.currentTimeMillis()}.pdf")
            try {
                FileOutputStream(file).use { output -> document.writeTo(output) }
            } finally {
                document.close()
            }
            file
        }.getOrNull()
    }

    private fun calculateEventHeight(event: LeakEvent, paint: Paint, maxWidth: Float): Float {
        var height = 30f // Base height for header
        
        if (event.reason.isNotBlank()) {
            height += 14f + (wrapParagraph(paint, event.reason, maxWidth).size * LINE_HEIGHT) + 6f
        }

        val formattedDetails = formatEventDetails(event.details)
        height += 14f + (wrapParagraph(paint, formattedDetails, maxWidth).size * LINE_HEIGHT)
        
        if (event.hashedPII.isNotBlank()) {
            height += 6f + 14f + (wrapParagraph(paint, event.hashedPII, maxWidth).size * LINE_HEIGHT)
        }
        
        return height + 20f
    }

    private fun wrapParagraph(paint: Paint, text: String, maxWidth: Float): List<String> {
        if (text.isBlank()) return emptyList()
        val lines = mutableListOf<String>()
        text.split('\n').forEach { paragraph ->
            if (paragraph.isBlank()) {
                lines += ""
            } else {
                var current = StringBuilder()
                paragraph.split(Regex("\\s+")).forEach wordLoop@{ word ->
                    if (word.isBlank()) return@wordLoop
                    val candidate = if (current.isEmpty()) word else "${current} $word"
                    if (paint.measureText(candidate) <= maxWidth) {
                        if (current.isEmpty()) {
                            current.append(word)
                        } else {
                            current.append(' ').append(word)
                        }
                    } else {
                        if (current.isNotEmpty()) {
                            lines += current.toString()
                        }
                        current = StringBuilder(word)
                    }
                }
                if (current.isNotEmpty()) {
                    lines += current.toString()
                }
            }
        }
        return lines
    }

    private fun resolveLabelForEvent(event: LeakEvent): String {
        val labelCandidate = event.extractValue("label")
        val packageCandidate = event.extractValue("app") ?: event.extractValue("source")
        val fallback = when {
            !labelCandidate.isNullOrBlank() -> labelCandidate
            !packageCandidate.isNullOrBlank() -> packageCandidate
            event.type.equals("CLIPBOARD", ignoreCase = true) -> getString(R.string.accessibility_service_label)
            else -> getString(R.string.leak_summary_unknown_app)
        }
        return resolvePackageLabel(packageCandidate, fallback)
    }

    private fun sharePdf(file: File) {
        val authority = "${applicationContext.packageName}.provider"
        val uri: Uri = FileProvider.getUriForFile(this, authority, file)

        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, getString(R.string.export_pdf_subject))
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        startActivity(Intent.createChooser(shareIntent, getString(R.string.export_pdf_title)))
    }

    private fun resolvePackageLabel(packageName: String?, fallback: String): String {
        if (!packageName.isNullOrBlank()) {
            runCatching { packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString() }
                .onSuccess { return it }
        }
        if (fallback.isNotBlank()) {
            return fallback
        }
        return getString(R.string.leak_summary_unknown_app)
    }

    private fun LeakEvent.extractValue(token: String): String? {
        val regex = Regex("${token}=([^,;]+)")
        return regex.find(details)?.groupValues?.getOrNull(1)?.trim()
    }

    private fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) return

        requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 100)
    }

    override fun onResume() {
        super.onResume()
        if (!pendingNetworkMonitorStart) return

        if (TrafficUsageProvider.hasUsageAccess(this)) {
            pendingNetworkMonitorStart = false
            requestVpnConsent()
        } else {
            pendingNetworkMonitorStart = false
            if (binding.switchNetworkMonitor.isChecked) {
                binding.switchNetworkMonitor.isChecked = false
            }
            Toast.makeText(this, R.string.usage_access_toast, Toast.LENGTH_LONG).show()
        }
    }

    private fun ensureUsageAccessPermission(): Boolean {
        if (TrafficUsageProvider.hasUsageAccess(this)) {
            return true
        }

        pendingNetworkMonitorStart = true
        Toast.makeText(this, R.string.usage_access_toast, Toast.LENGTH_LONG).show()

        AlertDialog.Builder(this)
            .setTitle(R.string.usage_access_title)
            .setMessage(R.string.usage_access_message)
            .setPositiveButton(R.string.open_settings) { _, _ ->
                startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS))
            }
            .setNegativeButton(android.R.string.cancel) { _, _ ->
                pendingNetworkMonitorStart = false
                binding.switchNetworkMonitor.isChecked = false
            }
            .setOnCancelListener {
                pendingNetworkMonitorStart = false
                binding.switchNetworkMonitor.isChecked = false
            }
            .show()

        return false
    }

    companion object {
        private const val PDF_PAGE_WIDTH = 595
        private const val PDF_PAGE_HEIGHT = 842
        private const val PDF_MARGIN = 40
        private const val LINE_HEIGHT = 18f
        private const val SECTION_SPACING = 12f
    }
}
