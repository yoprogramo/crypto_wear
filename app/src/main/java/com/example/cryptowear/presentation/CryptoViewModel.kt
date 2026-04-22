package com.example.cryptowear.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cryptowear.data.CryptoPrice
import com.example.cryptowear.data.CryptoRepository
import com.example.cryptowear.data.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CryptoViewModel : ViewModel() {
    
    private val repository = CryptoRepository(RetrofitClient.binanceApi)
    
    private val _cryptoList = MutableStateFlow<List<CryptoPrice>>(emptyList())
    val cryptoList: StateFlow<List<CryptoPrice>> = _cryptoList
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    private val _lastUpdated = MutableStateFlow<Long?>(null)
    val lastUpdated: StateFlow<Long?> = _lastUpdated
    
    fun refreshData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val prices = repository.getPrices()
                _cryptoList.value = prices
                _lastUpdated.value = System.currentTimeMillis()
            } catch (e: Exception) {
                // Keep existing data on error
            } finally {
                _isLoading.value = false
            }
        }
    }
}