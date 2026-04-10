package com.example.lonelyslab.data.sensor

import com.example.lonelyslab.domain.model.SensorSnapshot
import com.example.lonelyslab.domain.model.WindowSensorSample
import kotlinx.coroutines.flow.StateFlow

interface SensorRepository{
    val sensorSnapshot: StateFlow<SensorSnapshot>

    fun startMonitoring()
    fun stopMonitoring()
    fun recordTouch()
    fun getWindowSamples(): List<WindowSensorSample>
}