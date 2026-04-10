package com.example.lonelyslab.domain.model

data class SensorSnapshot(
    val lightLux: Float = 0f,
    val accelX: Float = 0f,
    val accelY: Float = 0f,
    val accelZ: Float = 0f,
    val touchCount: Int = 0,
    val orientation: Int = 0
)