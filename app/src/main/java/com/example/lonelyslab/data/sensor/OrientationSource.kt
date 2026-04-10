package com.example.lonelyslab.data.sensor

import android.content.Context
import android.view.OrientationEventListener


class OrientationSource(
    context: Context,
    private val onOrientationUpdate: (Int) -> Unit
) {

    private val orientationListener =
        object : OrientationEventListener(context) {

            override fun onOrientationChanged(orientation: Int) {

                if (orientation == ORIENTATION_UNKNOWN) return

                onOrientationUpdate(orientation)
            }
        }

    fun start() {
        orientationListener.enable()
    }

    fun stop() {
        orientationListener.disable()
    }
}


//class OrientationSource(
//    context: Context,
//    private val onOrientationChanged: (Int) -> Unit
//){
//    private val orientationListener =
//        object : OrientationEventListener(context) {
//            override fun onOrientationChanged(orientation: Int) {
//                if (orientation == ORIENTATION_UNKNOWN) return
//
//                onOrientationChanged(orientation)
//            }
//        }
//    fun start(){
//        orientationListener.enable()
//    }
//    fun stop(){
//        orientationListener.disable()
//    }
//}