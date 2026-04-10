package com.example.lonelyslab.domain.model

import android.view.Window
import kotlin.math.sqrt

//class FeatureExtractor{
//    fun extract(samples: List<WindowSensorSample>): FeatureVector {
//        if (samples.isEmpty()) return FeatureVector()
//
//        val lightValues = samples.map { it.lightLux }
//
//        val accelMagnitudes = samples.map { sample ->
//            sqrt(
//                (sample.accelX * sample.accelX) +
//                        (sample.accelY * sample.accelY) +
//                        (sample.accelZ * sample.accelZ)
//            )
//        }
//        val avgLight = lightValues.average().toFloat()
//        val lightStd = calculateStd(lightValues)
//
//        val accelMagnitudeMean = accelMagnitudes.average().toFloat()
//        val accelMagnitudeStd = calculateStd(accelMagnitudes)
//
//        val recentTouchCount = samples.maxOfOrNull { it.touchCount } ?: 0
//
//        val orientationChanges = samples.zipWithNext().count { (a, b) -> kotlin.math.abs(a.orientation - b.orientation) > 15 }
//
//        return FeatureVector(
//            avgLight = avgLight,
//            lightStd = lightStd,
//            accelMagnitudeMean = accelMagnitudeMean,
//            accelMagnitudeStd = accelMagnitudeStd,
//            recentTouchCount = recentTouchCount,
//            sampleCount = samples.size,
//            orientationChangeCount = orientationChanges
//        )
//    }
//
//    private fun calculateStd(values: List<Float>): Float {
//        if (values.isEmpty()) return 0f
//
//        val mean = values.average()
//        val variance = values
//            .map{ (it - mean) * (it - mean)}
//            .average()
//
//        return sqrt(variance).toFloat()
//    }
//}


class FeatureExtractor {

    fun extract(samples: List<WindowSensorSample>): FeatureVector {
        if (samples.isEmpty()) return FeatureVector()

        val lightValues = samples.map { it.lightLux }

        val accelMagnitudes = samples.map { sample ->
            sqrt(
                (sample.accelX * sample.accelX) +
                        (sample.accelY * sample.accelY) +
                        (sample.accelZ * sample.accelZ)
            )
        }

        val avgLight = lightValues.average().toFloat()
        val lightStd = calculateStd(lightValues)

        val accelMagnitudeMean = accelMagnitudes.average().toFloat()
        val accelMagnitudeStd = calculateStd(accelMagnitudes)

        val recentTouchCount = samples.maxOfOrNull { it.touchCount } ?: 0

        val orientationBuckets = samples.map { sample ->
            toOrientationBucket(sample.orientation)
        }

        val orientationChanges = orientationBuckets
            .zipWithNext()
            .count { (a, b) -> a != b }

        return FeatureVector(
            avgLight = avgLight,
            lightStd = lightStd,
            accelMagnitudeMean = accelMagnitudeMean,
            accelMagnitudeStd = accelMagnitudeStd,
            recentTouchCount = recentTouchCount,
            sampleCount = samples.size,
            orientationChangeCount = orientationChanges
        )
    }

    private fun calculateStd(values: List<Float>): Float {
        if (values.isEmpty()) return 0f

        val mean = values.average()
        val variance = values
            .map { (it - mean) * (it - mean) }
            .average()

        return sqrt(variance).toFloat()
    }

    private fun toOrientationBucket(orientation: Int): Int {
        return when (orientation) {
            in 315..359, in 0..44 -> 0
            in 45..134 -> 1
            in 135..224 -> 2
            in 225..314 -> 3
            else -> -1
        }
    }
}