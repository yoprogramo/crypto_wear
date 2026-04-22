package com.example.cryptowear.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext

class CryptoRepository(private val api: BinanceApiService) {
    
    private val cryptoSymbols = mapOf(
        "BTCUSDT" to "Bitcoin",
        "ETHUSDT" to "Ethereum",
        "SOLUSDT" to "Solana",
        "BNBUSDT" to "BNB",
        "XRPUSDT" to "XRP",
        "ADAUSDT" to "Cardano",
        "DOGEUSDT" to "Dogecoin",
        "DOTUSDT" to "Polkadot",
        "AVAXUSDT" to "Avalanche",
        "TRXUSDT" to "TRON",
        "LINKUSDT" to "Chainlink",
        "MATICUSDT" to "Polygon",
        "LTCUSDT" to "Litecoin",
        "UNIUSDT" to "Uniswap",
        "ATOMUSDT" to "Cosmos"
    )
    
    suspend fun getPrices(symbols: List<String> = cryptoSymbols.keys.toList()): List<CryptoPrice> = 
        withContext(Dispatchers.IO) {
            symbols.map { symbol ->
                async {
                    fetchCryptoPrice(symbol)
                }
            }.awaitAll().filterNotNull()
        }
    
    private suspend fun fetchCryptoPrice(symbol: String): CryptoPrice? {
        return try {
            coroutineScope {
                val priceDeferred = async { api.getPrice(symbol) }
                val changeDeferred = async { api.get24hrChange(symbol) }
                
                val priceResponse = priceDeferred.await()
                val changeResponse = changeDeferred.await()
                
                val price = if (priceResponse.isSuccessful) {
                    priceResponse.body()?.price?.toDoubleOrNull()
                } else null
                
                val change = if (changeResponse.isSuccessful) {
                    changeResponse.body()?.priceChangePercent?.toDoubleOrNull()
                } else null
                
                CryptoPrice(
                    symbol = symbol.replace("USDT", ""),
                    name = cryptoSymbols[symbol] ?: symbol,
                    price = price,
                    change24h = change
                )
            }
        } catch (e: Exception) {
            null
        }
    }
}