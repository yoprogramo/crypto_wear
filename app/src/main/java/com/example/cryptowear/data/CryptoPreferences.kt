package com.example.cryptowear.data

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class CryptoPreferences(context: Context) {
    
    private val prefs: SharedPreferences = 
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    
    var selectedCryptos: Set<String>
        get() = prefs.getStringSet(KEY_SELECTED_CRYPTOS, DEFAULT_CRYPTOS) ?: DEFAULT_CRYPTOS
        set(value) = prefs.edit { putStringSet(KEY_SELECTED_CRYPTOS, value) }
    
    companion object {
        private const val PREFS_NAME = "crypto_wear_prefs"
        private const val KEY_SELECTED_CRYPTOS = "selected_cryptos"
        private val DEFAULT_CRYPTOS = setOf("BTC", "ETH", "SOL")
    }
}