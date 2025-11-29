// Snippet for consent flows in MainActivity.kt of the main app
import android.accessibilityservice.AccessibilityServiceInfo
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.view.accessibility.AccessibilityManager
import android.net.VpnService
import androidx.core.content.ContextCompat

private fun requestAccessibilityConsent() {
    AlertDialog.Builder(this)
        .setTitle("Enable Accessibility Service")
        .setMessage("This app needs accessibility access to monitor clipboard for data leaks. We only log anonymized metadata with your consent. No raw data is stored.")
        .setPositiveButton("Enable") { _, _ ->
            val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
            startActivity(intent)
        }
        .setNegativeButton("Cancel", null)
        .show()
}

private fun isAccessibilityEnabled(): Boolean {
    val am = getSystemService(Context.ACCESSIBILITY_SERVICE) as AccessibilityManager
    val enabledServices = am.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK)
    return enabledServices.any { it.id.contains(packageName) }
}

// Call in onCreate or button click: if (!isAccessibilityEnabled()) requestAccessibilityConsent()

private fun requestVpnConsent() {
    AlertDialog.Builder(this)
        .setTitle("Enable VPN Service")
        .setMessage("This app uses a local VPN to monitor network traffic metadata for data leaks. No raw data is captured. Consent required.")
        .setPositiveButton("Enable") { _, _ ->
            val intent = VpnService.prepare(this)
            if (intent != null) {
                startActivityForResult(intent, VPN_REQUEST_CODE)
            } else {
                ContextCompat.startForegroundService(
                    this,
                    Intent(this, DataLeakVpnService::class.java)
                )
            }
        }
        .setNegativeButton("Cancel", null)
        .show()
}

// In onActivityResult: if (requestCode == VPN_REQUEST_CODE && resultCode == RESULT_OK) startService(...)