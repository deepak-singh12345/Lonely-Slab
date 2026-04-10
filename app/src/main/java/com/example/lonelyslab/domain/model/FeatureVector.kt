package com.example.lonelyslab.domain.model


//data class FeatureVector(
//    val avgLight: Float = 0f,
//    val lightStd: Float = 0f,
//    val accelMagnitudeMean: Float = 0f,
//    val accelMagnitudeStd: Float = 0f,
//    val orientationChangeCount: Float = 0f,
//    val recentTouchCount: Float = 0f,
//    val secondsSinceLastTouch: Float = 0f
//)

data class FeatureVector(
    val avgLight: Float = 0f,
    val lightStd: Float = 0f,
    val accelMagnitudeMean: Float = 0f,
    val accelMagnitudeStd: Float = 0f,
    val recentTouchCount: Int = 0,
    val sampleCount: Int = 0,
    val orientationChangeCount: Int = 0
)