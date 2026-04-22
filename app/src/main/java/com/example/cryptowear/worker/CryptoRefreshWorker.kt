package com.example.cryptowear.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.cryptowear.data.CryptoRepository
import com.example.cryptowear.data.RetrofitClient

class CryptoRefreshWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {
    
    private val repository = CryptoRepository(RetrofitClient.binanceApi)
    
    override suspend fun doWork(): Result {
        return try {
            repository.getPrices()
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}