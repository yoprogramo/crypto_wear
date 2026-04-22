package com.example.cryptowear.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.material.*

@Composable
fun CryptoDetailScreen(
    symbol: String,
    viewModel: CryptoViewModel = viewModel()
) {
    val cryptoList by viewModel.cryptoList.collectAsState()
    val crypto = cryptoList.find { it.symbol == symbol }
    
    Scaffold(
        timeText = { TimeText() },
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            crypto?.let { data ->
                Text(
                    text = data.name,
                    style = MaterialTheme.typography.title2,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = data.symbol,
                    style = MaterialTheme.typography.body2,
                    color = MaterialTheme.colors.onSurfaceVariant
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                if (data.isLoading) {
                    CircularProgressIndicator()
                } else {
                    Text(
                        text = data.formattedPrice,
                        style = MaterialTheme.typography.display1,
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    val changeColor = if (data.isPositive) 
                        androidx.compose.ui.graphics.Color(0xFF4CAF50)
                    else 
                        androidx.compose.ui.graphics.Color(0xFFF44336)
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (data.isPositive) "▲" else "▼",
                            color = changeColor,
                            style = MaterialTheme.typography.title3
                        )
                        
                        Spacer(modifier = Modifier.width(4.dp))
                        
                        Text(
                            text = data.formattedChange,
                            style = MaterialTheme.typography.title3,
                            color = changeColor
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    CompactChip(
                        onClick = { viewModel.refreshData() },
                        label = { Text("Refresh") }
                    )
                }
            } ?: run {
                Text(
                    text = "Crypto not found",
                    style = MaterialTheme.typography.body1,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}