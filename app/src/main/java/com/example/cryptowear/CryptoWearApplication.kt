package com.example.cryptowear

import android.app.Application
import androidx.work.*
import com.example.cryptowear.worker.CryptoRefreshWorker
import java.util.concurrent.TimeUnit

class CryptoWearApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        setupPeriodicRefresh()
    }
    
    private fun setupPeriodicRefresh() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .setRequiresBatteryNotLow(true)
            .build()
        
        val refreshWorkRequest = PeriodicWorkRequestBuilder<CryptoRefreshWorker>(
            15, TimeUnit.MINUTES
        )
            .setConstraints(constraints)
            .build()
        
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "crypto_refresh_work",
            ExistingPeriodicWorkPolicy.KEEP,
            refreshWorkRequest
        )
    }
}