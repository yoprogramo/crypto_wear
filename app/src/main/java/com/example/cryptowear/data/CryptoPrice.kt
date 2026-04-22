package com.example.cryptowear.data

data class CryptoPrice(
    val symbol: String,
    val name: String,
    val price: Double?,
    val change24h: Double?,
    val lastUpdated: Long = System.currentTimeMillis()
) {
    val isLoading: Boolean
        get() = price == null
    
    val formattedPrice: String
        get() = price?.let { String.format("$%.2f", it) } ?: "---"
    
    val formattedChange: String
        get() = change24h?.let { String.format("%.2f%%", it) } ?: "---"
    
    val isPositive: Boolean
        get() = (change24h ?: 0.0) >= 0
}