package com.example.leakyapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

/**
 * Receives remote commands from laptop via ADB broadcasts
 * Commands: send_location, send_clipboard, send_media
 */
class RemoteCommandReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_REMOTE_COMMAND) return
        
        val command = intent.getStringExtra("command") ?: return
        Log.d(TAG, "Received remote command: $command")
        
        when (command) {
            "send_location" -> {
                launchActivityWithAction(context, EXTRA_ACTION_LOCATION)
            }
            "send_clipboard" -> {
                launchActivityWithAction(context, EXTRA_ACTION_CLIPBOARD)
            }
            "send_media" -> {
                val count = intent.getIntExtra("count", 2)
                launchActivityWithAction(context, EXTRA_ACTION_MEDIA, count)
            }
            else -> {
                Log.w(TAG, "Unknown command: $command")
            }
        }
    }
    
    private fun launchActivityWithAction(context: Context, action: String, mediaCount: Int = 0) {
        val launchIntent = Intent(context, LeakyMainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(EXTRA_REMOTE_ACTION, action)
            if (action == EXTRA_ACTION_MEDIA && mediaCount > 0) {
                putExtra(EXTRA_MEDIA_COUNT, mediaCount)
            }
        }
        context.startActivity(launchIntent)
    }
    
    companion object {
        private const val TAG = "RemoteCommandReceiver"
        const val ACTION_REMOTE_COMMAND = "com.example.leakyapp.REMOTE_COMMAND"
        const val EXTRA_REMOTE_ACTION = "extra_remote_action"
        const val EXTRA_ACTION_LOCATION = "action_location"
        const val EXTRA_ACTION_CLIPBOARD = "action_clipboard"
        const val EXTRA_ACTION_MEDIA = "action_media"
        const val EXTRA_MEDIA_COUNT = "extra_media_count"
    }
}
