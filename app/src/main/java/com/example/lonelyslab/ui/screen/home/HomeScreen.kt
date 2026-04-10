package com.example.lonelyslab.ui.screen.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel



@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .clickable{ viewModel.recordTouch() }
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Pocket Presence Detector",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Current Context: ${uiState.currentContext}")
        Text(text = "Raw Context: ${uiState.rawContext}")
        Text(text = "Recent Contexts: ${uiState.recentContext.joinToString()}")
        Text(text = "Light: ${uiState.lightLux}")
        Text(text = "Accelerometer X: ${uiState.accelX}")
        Text(text = "Accelerometer Y: ${uiState.accelY}")
        Text(text = "Accelerometer Z: ${uiState.accelZ}")
        Text(text = "Recent Touch Count: ${uiState.touchCount}")
        Text(text = "Orientation Changes: ${uiState.orientationChangeCount}")
        Text(text = "Buffered Samples: ${uiState.bufferedSampleCount}")
        Text(text = "Average Light: ${uiState.avgLight}")
        Text(text = "Light Std Dev: ${uiState.lightStd}")
        Text(text = "Accel Magnitude Mean: ${uiState.accelMagnitude}")
        Text(text = "Accel Magnitude Std Dev: ${uiState.accelMagnitudeStd}")
        Text(text = "Monitoring: ${uiState.isMonitoring}")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { viewModel.toggleMonitoring() }) {
            Text(
                text = if (uiState.isMonitoring) {
                    "Stop Monitoring"
                } else {
                    "Start Monitoring"
                }
            )
        }
    }
}