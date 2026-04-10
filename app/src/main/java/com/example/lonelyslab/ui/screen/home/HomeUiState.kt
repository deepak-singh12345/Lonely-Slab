package com.example.lonelyslab.ui.screen.home

import com.example.lonelyslab.domain.model.PhoneContext

data class HomeUiState(
    val currentContext: PhoneContext = PhoneContext.UNKNOWN,
    val rawContext: PhoneContext = PhoneContext.UNKNOWN,
    val recentContext: List<PhoneContext> = emptyList(),
    val lightLux: Float = 0f,
    val accelX: Float = 0f,
    val accelY: Float = 0f,
    val accelZ: Float = 0f,
    val touchCount: Int = 0,
    val isMonitoring: Boolean = false,
    val bufferedSampleCount: Int = 0,
    val avgLight: Float = 0f,
    val lightStd: Float = 0f,
    val accelMagnitude: Float = 0f,
    val accelMagnitudeStd: Float = 0f,
    val orientationChangeCount: Int = 0
)