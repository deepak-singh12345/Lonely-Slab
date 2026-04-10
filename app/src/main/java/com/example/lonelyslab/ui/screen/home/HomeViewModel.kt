package com.example.lonelyslab.ui.screen.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lonelyslab.data.sensor.SensorRepository
import com.example.lonelyslab.data.sensor.SensorRepositoryImpl
import com.example.lonelyslab.domain.classifier.RuleBasedContextClassifier
import com.example.lonelyslab.domain.engine.ContextSmoother
import com.example.lonelyslab.domain.model.FeatureExtractor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    application: Application
): AndroidViewModel(application) {
    private val sensorRepository: SensorRepository = SensorRepositoryImpl(application)
    private val _uiState = MutableStateFlow(HomeUiState())
    private val featureExtractor = FeatureExtractor()
    private val classifier = RuleBasedContextClassifier()
    private val contextSmoother = ContextSmoother()
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            sensorRepository.sensorSnapshot.collect { snapshot ->
                val windowedSamples = sensorRepository.getWindowSamples()
                val features = featureExtractor.extract(windowedSamples)
                val predictedContext = classifier.classify(features)
                val smoothedContext = contextSmoother.smooth(predictedContext)

                _uiState.value = _uiState.value.copy(
                    lightLux = snapshot.lightLux,
                    accelX = snapshot.accelX,
                    accelY = snapshot.accelY,
                    accelZ = snapshot.accelZ,
                    touchCount = snapshot.touchCount,
//                    bufferedSampleCount = sensorRepository.getWindowSamples().size,
                    bufferedSampleCount = windowedSamples.size,
                    avgLight = features.avgLight,
                    lightStd = features.lightStd,
                    accelMagnitude = features.accelMagnitudeMean,
                    accelMagnitudeStd = features.accelMagnitudeStd,
                    orientationChangeCount = features.orientationChangeCount,
//                    currentContext = predictedContext,
//                    recentContext = contextSmoother.getHistory()
                    currentContext = smoothedContext,
                    rawContext = predictedContext,
                    recentContext = contextSmoother.getHistory()
                )
            }
        }
    }

    fun toggleMonitoring() {
        val shouldStart = !_uiState.value.isMonitoring

        if (shouldStart){
            sensorRepository.startMonitoring()
        } else {
            sensorRepository.stopMonitoring()
        }

        _uiState.value = _uiState.value.copy(
            isMonitoring = shouldStart,
            currentContext = if (shouldStart) _uiState.value.currentContext else com.example.lonelyslab.domain.model.PhoneContext.UNKNOWN,
            rawContext = if (shouldStart) _uiState.value.rawContext else com.example.lonelyslab.domain.model.PhoneContext.UNKNOWN,
            recentContext = if (shouldStart) _uiState.value.recentContext else emptyList()
        )

    }

    fun recordTouch() {
        sensorRepository.recordTouch()

//        val snapshot = sensorRepository.sensorSnapshot.value
//        _uiState.value = _uiState.value.copy(
//            touchCount = snapshot.touchCount
//        )
    }
}