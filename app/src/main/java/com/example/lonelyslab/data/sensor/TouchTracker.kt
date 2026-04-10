package com.example.lonelyslab.data.sensor

class TouchTracker(
    private val windowMillis: Long = 5_000L
){
    private val touchTimestamps = mutableListOf<Long>()

    fun recordTouch() {
        val now = System.currentTimeMillis()
        touchTimestamps.add(now)
        trimOldTouches(now)
    }

    fun getRecentTouchCount(): Int {
        val now = System.currentTimeMillis()
        trimOldTouches(now)
        return touchTimestamps.size
    }

    fun clear() {
        touchTimestamps.clear()
    }

    private fun trimOldTouches(now: Long){
        touchTimestamps.removeAll { now - it > windowMillis }
    }
}