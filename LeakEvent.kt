package com.example.dataleakprevent

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "leak_events")
data class LeakEvent(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val type: String,  // e.g., "NETWORK", "CLIPBOARD"
    val details: String,  // Metadata only
    val hashedPII: String,  // Hashed for anonymization
    val reason: String
)