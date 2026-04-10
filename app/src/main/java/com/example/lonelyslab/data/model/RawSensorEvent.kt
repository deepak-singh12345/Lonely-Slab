package com.example.lonelyslab.data.model

data class RawSensorEvent(
    val timestamp: Long,
    val type: SensorEventType,
    val values: List<Float>
)