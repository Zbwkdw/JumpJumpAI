package com.jumpjump.ai

import android.content.Context
import kotlin.math.max
import kotlin.math.min

class LearningEngine(context: Context) {

    private val db = context.getSharedPreferences(
        "jump_ai_learning",
        Context.MODE_PRIVATE
    )

    private var factor = db.getFloat("factor", 1.35f)

    private var samples = db.getInt("samples", 0)

    fun predict(distance: Float): Long {
        return (distance * factor)
            .toLong()
            .coerceIn(100L, 2500L)
    }

    // error:
    // 正数代表跳过头
    // 负数代表跳得不够
    fun learn(
        distance: Float,
        error: Float
    ) {
        if (distance <= 0f) return

        val rate = 0.05f

        val adjustment = rate * error / distance

        factor = (factor - adjustment)
            .coerceIn(0.1f, 10f)

        samples++

        db.edit()
            .putFloat("factor", factor)
            .putInt("samples", samples)
            .apply()
    }

    fun getFactor(): Float = factor

    fun getSamples(): Int = samples
}
