package com.example.lonelyslab.data.buffer

import com.example.lonelyslab.domain.model.WindowSensorSample

class RollingWindowBuffer(
    private val windowMillis: Long = 5_000L
){
    private val samples = mutableListOf<WindowSensorSample>()

    fun addSample(sample: WindowSensorSample){
        samples.add(sample)
        trimOldSamples(sample.timestamp)
    }

    fun getSamples(): List<WindowSensorSample>{
        return samples.toList()
    }

    fun clear() {
        samples.clear()
    }

    private fun trimOldSamples(currentTime: Long){
        samples.removeAll { currentTime - it.timestamp > windowMillis }
    }
}