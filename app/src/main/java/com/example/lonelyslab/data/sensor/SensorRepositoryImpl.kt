package com.example.lonelyslab.data.sensor

import android.content.Context
import com.example.lonelyslab.data.buffer.RollingWindowBuffer
import com.example.lonelyslab.domain.model.SensorSnapshot
import com.example.lonelyslab.domain.model.WindowSensorSample
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SensorRepositoryImpl(
    private val context: Context
): SensorRepository {
    private val _sensorSnapshot = MutableStateFlow(SensorSnapshot())
    override val sensorSnapshot: StateFlow<SensorSnapshot> = _sensorSnapshot.asStateFlow()

    private val rollingWindowBuffer = RollingWindowBuffer()
    private val touchTracker = TouchTracker()

    private val orientationSource = OrientationSource(context) { orientation ->
        val updatedSnapshot = _sensorSnapshot.value.copy(
            orientation = orientation
        )
        _sensorSnapshot.value = updatedSnapshot
        appendCurrentSnapshotToBuffer(updatedSnapshot
        )
    }

    private val lightSensorSource = LightSensorSource(context) { lux ->
        val updatedSnapshot = _sensorSnapshot.value.copy(
            lightLux = lux
        )
        _sensorSnapshot.value = updatedSnapshot
        appendCurrentSnapshotToBuffer(updatedSnapshot)
    }

    private val accelerometerSource = AccelerometerSource(context) {x, y, z ->
        val updatedSnapshot = _sensorSnapshot.value.copy(
            accelX = x,
            accelY = y,
            accelZ = z
        )
        _sensorSnapshot.value = updatedSnapshot
        appendCurrentSnapshotToBuffer(updatedSnapshot)
    }

    override fun startMonitoring() {
        lightSensorSource.start()
        accelerometerSource.start()
        orientationSource.start()
    }

    override fun stopMonitoring() {
        lightSensorSource.stop()
        accelerometerSource.stop()
        orientationSource.stop()
        rollingWindowBuffer.clear()
        touchTracker.clear()
    }

    override fun recordTouch() {
        touchTracker.recordTouch()
        val updatedSnapshot = _sensorSnapshot.value.copy(
            touchCount = _sensorSnapshot.value.touchCount + 1
        )
        _sensorSnapshot.value = updatedSnapshot
        appendCurrentSnapshotToBuffer(updatedSnapshot)
    }

    override fun getWindowSamples(): List<WindowSensorSample> {
        return rollingWindowBuffer.getSamples()
    }

    private fun appendCurrentSnapshotToBuffer(snapshot: SensorSnapshot) {
        val refreshSnapshot = snapshot.copy(
            touchCount = touchTracker.getRecentTouchCount()
        )

        _sensorSnapshot.value = refreshSnapshot

        rollingWindowBuffer.addSample(
            WindowSensorSample(
                timestamp = System.currentTimeMillis(),
                lightLux = snapshot.lightLux,
                accelX = snapshot.accelX,
                accelY = snapshot.accelY,
                accelZ = snapshot.accelZ,
                touchCount = snapshot.touchCount,
                orientation = snapshot.orientation
            )
        )
    }
}