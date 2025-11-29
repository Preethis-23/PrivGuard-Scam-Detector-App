package com.example.dataleakprevent

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import android.util.Log
import java.util.Locale
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.util.LinkedHashSet

class LeakMonitorViewModel(private val repository: LeakEventRepository) : ViewModel() {

    data class UiState(
        val events: List<LeakEvent> = emptyList(),
        val appSummaries: List<AppLeakSummary> = emptyList()
    )

    data class AppLeakSummary(
        val key: String,
        val packageName: String?,
        val labelHint: String,
        val leakCount: Int,
        val leakReasons: Set<String>,
        val lastTimestamp: Long,
        val eventTypes: Set<String>,
        val recentEvents: List<LeakEvent>
    )

    private val eventsState: StateFlow<List<LeakEvent>> = repository.allEvents
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val uiState: StateFlow<UiState> = eventsState
        .map { events ->
            UiState(
                events = events,
                appSummaries = buildSummaries(events)
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UiState()
        )

    suspend fun getEventsForExport(): List<LeakEvent> = repository.getAllEvents()

    private fun buildSummaries(events: List<LeakEvent>): List<AppLeakSummary> {
        if (events.isEmpty()) {
            Log.d("LeakMonitorViewModel", "No leak events available for summaries")
            return emptyList()
        }

        Log.d("LeakMonitorViewModel", "Building summaries for ${events.size} events")

        val grouped = events.groupBy { it.toBucket() }
        return grouped.map { (bucket, bucketEvents) ->
            val reasons = LinkedHashSet<String>().apply {
                bucketEvents.forEach { event ->
                    event.reason.split(';', ',')
                        .map { it.trim() }
                        .filter { it.isNotEmpty() }
                        .forEach { add(it) }
                }
            }
            val eventTypes = LinkedHashSet<String>().apply {
                bucketEvents.forEach { event -> add(event.type) }
            }
            val recent = bucketEvents.sortedByDescending { it.timestamp }.take(10)
            AppLeakSummary(
                key = bucket.key,
                packageName = bucket.packageName,
                labelHint = bucket.labelHint,
                leakCount = bucketEvents.size,
                leakReasons = reasons,
                lastTimestamp = bucketEvents.maxOfOrNull { it.timestamp } ?: 0L,
                eventTypes = eventTypes,
                recentEvents = recent
            )
        }.sortedByDescending { it.lastTimestamp }
    }

    private fun LeakEvent.toBucket(): AppBucket {
        val normalizedType = type.uppercase(Locale.US)
        return when (normalizedType) {
            "NETWORK" -> {
                val pkg = extractValueFromDetails("app")?.takeIf { it.isNotBlank() }
                val label = extractValueFromDetails("label")?.takeIf { it.isNotBlank() }
                val fallback = label ?: pkg ?: "Unknown network client"
                val keySeed = pkg ?: label ?: details.hashCode().toString()
                AppBucket(
                    key = "NETWORK:${keySeed}",
                    packageName = pkg,
                    labelHint = fallback
                )
            }
            "CLIPBOARD" -> {
                val source = extractValueFromDetails("source")?.takeIf { it.isNotBlank() }
                val sanitized = when {
                    source == null -> "Clipboard"
                    source.equals("unknown", ignoreCase = true) -> "Clipboard"
                    else -> source
                }
                AppBucket(
                    key = "CLIPBOARD:${sanitized}",
                    packageName = if (sanitized == "Clipboard") null else sanitized,
                    labelHint = sanitized
                )
            }
            "MEDIA" -> {
                val pkg = extractValueFromDetails("source")?.takeIf { it.isNotBlank() }
                val label = extractValueFromDetails("label")?.takeIf { it.isNotBlank() }
                val fallback = label ?: pkg ?: "Media exfiltration"
                val keySeed = pkg ?: label ?: details.hashCode().toString()
                AppBucket(
                    key = "MEDIA:${keySeed}",
                    packageName = pkg,
                    labelHint = fallback
                )
            }
            else -> AppBucket(
                key = "OTHER:${normalizedType}:${details.hashCode()}",
                packageName = null,
                labelHint = normalizedType.ifBlank { "Unknown source" }
            )
        }
    }

    private fun LeakEvent.extractValueFromDetails(token: String): String? {
        val regex = Regex("${token}=([^,;]+)")
        return regex.find(details)?.groupValues?.getOrNull(1)?.trim()
    }

    private data class AppBucket(
        val key: String,
        val packageName: String?,
        val labelHint: String
    )

    class Factory(private val repository: LeakEventRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(LeakMonitorViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return LeakMonitorViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
