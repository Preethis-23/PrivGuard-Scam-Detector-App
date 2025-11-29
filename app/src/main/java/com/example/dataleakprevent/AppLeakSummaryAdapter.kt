package com.example.dataleakprevent

import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.dataleakprevent.databinding.ItemAppSummaryBinding
import com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.google.android.material.chip.Chip

class AppLeakSummaryAdapter(
    private val packageManager: PackageManager,
    private val onSummaryClick: (AppLeakSummary) -> Unit
) : ListAdapter<AppLeakSummary, AppLeakSummaryAdapter.ViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemAppSummaryBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemAppSummaryBinding) : RecyclerView.ViewHolder(binding.root) {
        private val formatter = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())

        fun bind(summary: AppLeakSummary) {
            binding.root.setOnClickListener { onSummaryClick(summary) }

            binding.txtAppName.text = resolveAppName(summary)
            val packageName = summary.packageName?.takeIf { it.isNotBlank() }
            binding.txtPackageName.text = packageName ?: ""
            binding.txtPackageName.visibility = if (packageName == null) View.GONE else View.VISIBLE
            val typeLabel = summary.eventTypes.joinToString(separator = " • ") { type ->
                type.lowercase(Locale.getDefault()).replaceFirstChar { char ->
                    char.titlecase(Locale.getDefault())
                }
            }.ifBlank { summary.labelHint }
            binding.txtLeakCount.text = binding.root.context.getString(
                R.string.leak_summary_count_format,
                summary.leakCount,
                typeLabel
            )
            val reasonList = summary.leakReasons.filter { it.isNotBlank() }
            val fallbackReason = binding.root.context.getString(R.string.leak_summary_generic_reason)
            val displayReasons = if (reasonList.isEmpty()) listOf(fallbackReason) else reasonList
            val preview = summary.recentEvents.firstOrNull()?.details?.let { extractDetailValue(it, "preview") }
            binding.txtLeakTypes.text = when {
                !preview.isNullOrBlank() -> binding.root.context.getString(R.string.clipboard_preview_prefix, preview)
                else -> typeLabel
            }
            binding.txtLastSeen.text = formatter.format(Date(summary.lastTimestamp))
            binding.imgAppIcon.setImageDrawable(resolveAppIcon(summary))

            binding.chipReasons.removeAllViews()
            val chipReasons = when {
                !preview.isNullOrBlank() -> displayReasons
                displayReasons.size > 1 -> displayReasons.drop(1)
                else -> emptyList()
            }
            val limitedReasons = chipReasons.take(4)
            limitedReasons.forEach { reason ->
                val chip = Chip(binding.root.context).apply {
                    text = reason
                    isClickable = false
                    isCheckable = false
                    isFocusable = false
                    setEnsureMinTouchTargetSize(false)
                }
                binding.chipReasons.addView(chip)
            }
            binding.chipReasons.visibility = if (limitedReasons.isEmpty()) View.GONE else View.VISIBLE
        }

        private fun resolveAppName(summary: AppLeakSummary): CharSequence {
            val packageName = summary.packageName
            if (!packageName.isNullOrBlank()) {
                runCatching { packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)) }
                    .onSuccess { return it }
            }
            return summary.labelHint.ifBlank {
                binding.root.context.getString(R.string.leak_summary_unknown_app)
            }
        }

        private fun resolveAppIcon(summary: AppLeakSummary): Drawable? {
            val packageName = summary.packageName
            if (!packageName.isNullOrBlank()) {
                runCatching { packageManager.getApplicationIcon(packageName) }
                    .onSuccess { return it }
            }
            return ContextCompat.getDrawable(binding.root.context, R.drawable.ic_security)
        }
    }

    private fun extractDetailValue(details: String, key: String): String? {
        val regex = Regex("$key=([^;]+)")
        return regex.find(details)?.groupValues?.getOrNull(1)?.trim()?.takeIf { it.isNotEmpty() }
    }

    private object DiffCallback : DiffUtil.ItemCallback<AppLeakSummary>() {
        override fun areItemsTheSame(oldItem: AppLeakSummary, newItem: AppLeakSummary): Boolean =
            oldItem.key == newItem.key

        override fun areContentsTheSame(oldItem: AppLeakSummary, newItem: AppLeakSummary): Boolean =
            oldItem == newItem
    }
}
