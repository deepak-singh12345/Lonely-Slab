package com.example.lonelyslab.domain.classifier

import com.example.lonelyslab.domain.model.FeatureVector
import com.example.lonelyslab.domain.model.PhoneContext

class RuleBasedContextClassifier {

    fun classify(features: FeatureVector): PhoneContext {

        if (
            features.accelMagnitudeStd < 0.10f &&
            features.orientationChangeCount < 2 &&
            features.recentTouchCount == 0
        ) {
            return PhoneContext.ON_TABLE
        }

        if (
            features.recentTouchCount > 0
        ) {
            return PhoneContext.IN_HAND
        }

        if (
            features.avgLight < 10f &&
            features.orientationChangeCount > 4 &&
            features.accelMagnitudeStd > 1.0f &&
            features.recentTouchCount == 0
        ) {
            return PhoneContext.IN_BAG
        }

        if (
            features.avgLight < 10f &&
            features.orientationChangeCount in 1..4 &&
            features.recentTouchCount == 0
        ) {
            return PhoneContext.IN_POCKET
        }

        if (
            features.orientationChangeCount > 2 &&
            features.accelMagnitudeStd > 0.15f
        ) {
            return PhoneContext.IN_HAND
        }

        return PhoneContext.UNKNOWN
    }
}

//fun classify(features: FeatureVector): PhoneContext {
//
//    if (
//        features.recentTouchCount > 0 ||
//        features.orientationChangeCount > 6
//    ) {
//        return PhoneContext.IN_HAND
//    }
//
//    if (
//        features.accelMagnitudeStd < 0.10f &&
//        features.orientationChangeCount < 2 &&
//        features.recentTouchCount == 0
//    ) {
//        return PhoneContext.ON_TABLE
//    }
//
//    if (
//        features.avgLight < 10f &&
//        features.orientationChangeCount in 2..8 &&
//        features.recentTouchCount == 0
//    ) {
//        return PhoneContext.IN_POCKET
//    }
//
//    if (
//        features.avgLight < 10f &&
//        features.orientationChangeCount > 8 &&
//        features.recentTouchCount == 0
//    ) {
//        return PhoneContext.IN_BAG
//    }
//
//    return PhoneContext.UNKNOWN
//}
//}