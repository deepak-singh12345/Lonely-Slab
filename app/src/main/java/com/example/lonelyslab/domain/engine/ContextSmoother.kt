package com.example.lonelyslab.domain.engine

import com.example.lonelyslab.domain.model.PhoneContext

class ContextSmoother(
    private val maxSize: Int = 5
){
    private val history = ArrayDeque<PhoneContext>()

    fun smooth(newContext: PhoneContext): PhoneContext {
        if (history.size == maxSize) {
            history.removeFirst()
        }
        history.addLast(newContext)

        return history
            .groupingBy { it }
            .eachCount()
            .maxByOrNull { it.value }
            ?.key ?: PhoneContext.UNKNOWN
    }

    fun getHistory(): List<PhoneContext>{
        return history.toList()
    }

    fun clear() {
        history.clear()
    }
}