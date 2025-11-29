package com.example.dataleakprevent

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LeakEventDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(event: LeakEvent)

    @Query("SELECT * FROM leak_events ORDER BY timestamp DESC")
    suspend fun getAll(): List<LeakEvent>

    @Query("SELECT * FROM leak_events ORDER BY timestamp DESC")
    fun observeAll(): Flow<List<LeakEvent>>

    // Add export function: e.g., to JSON for backend
    suspend fun exportLogs(): String =
        getAll().joinToString(separator = "\n") {
            "${it.timestamp},${it.type},${it.details},${it.hashedPII},${it.reason}"
        }
}