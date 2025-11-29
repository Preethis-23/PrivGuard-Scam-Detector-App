package com.example.dataleakprevent

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class LeakEventRepository(
    private val leakEventDao: LeakEventDao,
    private val scope: CoroutineScope
) {
    val allEvents: Flow<List<LeakEvent>> = leakEventDao.observeAll()

    fun logEvent(event: LeakEvent) {
        scope.launch(Dispatchers.IO) {
            leakEventDao.insert(event)
        }
    }

    suspend fun getAllEvents(): List<LeakEvent> = leakEventDao.getAll()
}
