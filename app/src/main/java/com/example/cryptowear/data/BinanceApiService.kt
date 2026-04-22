package com.example.cryptowear.data

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface BinanceApiService {
    @GET("api/v3/ticker/price")
    suspend fun getPrice(@Query("symbol") symbol: String): Response<PriceResponse>
    
    @GET("api/v3/ticker/24hr")
    suspend fun get24hrChange(@Query("symbol") symbol: String): Response<ChangeResponse>
}

data class PriceResponse(
    val symbol: String,
    val price: String
)

data class ChangeResponse(
    val symbol: String,
    val priceChangePercent: String
)