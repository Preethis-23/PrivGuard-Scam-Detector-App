package com.example.dataleakprevent

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class LeakMonitorApplication : Application() {
    private val applicationScope = CoroutineScope(SupervisorJob())

    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { LeakEventRepository(database.leakEventDao(), applicationScope) }
    
    override fun onCreate() {
        super.onCreate()
        // Initialize notification channel for leak alerts
        NotificationHelper.createNotificationChannel(this)
    }
}
