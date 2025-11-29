package com.example.dataleakprevent

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "leak_events")
data class LeakEvent(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val type: String,
    val details: String,
    val hashedPII: String,
    val reason: String
)
