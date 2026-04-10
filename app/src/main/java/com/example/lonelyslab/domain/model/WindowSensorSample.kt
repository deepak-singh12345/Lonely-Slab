package com.example.lonelyslab.domain.model

import java.sql.Timestamp

data class WindowSensorSample(
    val timestamp: Long,
    val lightLux: Float,
    val accelX: Float,
    val accelY: Float,
    val accelZ: Float,
    val touchCount: Int,
    val orientation: Int
)