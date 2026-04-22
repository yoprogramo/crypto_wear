package com.example.cryptowear.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.material.*
import com.example.cryptowear.data.CryptoPrice

@Composable
fun CryptoListScreen(
    onCryptoClick: (String) -> Unit,
    viewModel: CryptoViewModel = viewModel()
) {
    val cryptoList by viewModel.cryptoList.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val lastUpdated by viewModel.lastUpdated.collectAsState()
    
    LaunchedEffect(Unit) {
        viewModel.refreshData()
    }
    
    Scaffold(
        timeText = { TimeText() },
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) },
        positionIndicator = {
            if (cryptoList.size > 3) {
                PositionIndicator(
                    scalingLazyListState = rememberScalingLazyListState()
                )
            }
        }
    ) {
        ScalingLazyColumn(
            modifier = Modifier.fillMaxSize(),
            autoCentering = AutoCenteringParams(itemIndex = 0),
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 32.dp)
        ) {
            item {
                ListHeader {
                    Text(
                        text = "Crypto Wear",
                        style = MaterialTheme.typography.title3
                    )
                }
            }
            
            if (isLoading && cryptoList.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            } else {
                items(cryptoList) { crypto ->
                    CryptoListItem(
                        crypto = crypto,
                        onClick = { onCryptoClick(crypto.symbol) }
                    )
                }
            }
            
            item {
                lastUpdated?.let { time ->
                    Text(
                        text = "Updated: ${formatTime(time)}",
                        style = MaterialTheme.typography.caption3,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CryptoListItem(
    crypto: CryptoPrice,
    onClick: () -> Unit
) {
    Chip(
        onClick = onClick,
        label = {
            Text(
                text = crypto.name,
                maxLines = 1
            )
        },
        secondaryLabel = {
            if (crypto.isLoading) {
                Text("Loading...")
            } else {
                Text(
                    text = "${crypto.formattedPrice} • ${crypto.formattedChange}",
                    color = if (crypto.isPositive) 
                        androidx.compose.ui.graphics.Color.Green 
                    else 
                        androidx.compose.ui.graphics.Color.Red
                )
            }
        },
        icon = {
            Text(
                text = if (crypto.isPositive) "▲" else "▼",
                color = if (crypto.isPositive) 
                    androidx.compose.ui.graphics.Color.Green 
                else 
                    androidx.compose.ui.graphics.Color.Red,
                modifier = Modifier
                    .size(24.dp)
                    .wrapContentSize(align = Alignment.Center)
            )
        },
        colors = ChipDefaults.primaryChipColors(
            backgroundColor = MaterialTheme.colors.surface
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

private fun formatTime(timestamp: Long): String {
    val sdf = java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault())
    return sdf.format(java.util.Date(timestamp))
}