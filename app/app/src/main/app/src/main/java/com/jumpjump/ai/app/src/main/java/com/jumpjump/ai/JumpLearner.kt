package com.jumpjump.ai

import android.content.Context
import kotlin.math.abs

class JumpLearner(context: Context) {

    private val prefs = context.getSharedPreferences(
        "jump_learning", Context.MODE_PRIVATE
    )

    private var factor = prefs.getFloat("factor", 1.35f)

    // 根据距离预测按压时间
    fun predict(distance: Float): Long {
        return (distance * factor).toLong()
            .coerceIn(100L, 2000L)
    }

    // 根据跳跃结果学习
    fun learn(
        distance: Float,
        pressTime: Long,
        error: Float
    ) {
        if (distance <= 0 || pressTime <= 0) return

        val adjustment = (error / distance) * 0.05f

        factor = (factor - adjustment)
            .coerceIn(0.1f, 10f)

        prefs.edit()
            .putFloat("factor", factor)
            .apply()
    }

    fun getFactor(): Float = factor
}
