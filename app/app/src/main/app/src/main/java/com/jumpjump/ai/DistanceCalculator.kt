package com.jumpjump.ai

import kotlin.math.sqrt

class DistanceCalculator {

    // 计算棋子与目标平台中心的像素距离
    fun calculate(
        playerX: Float,
        playerY: Float,
        targetX: Float,
        targetY: Float
    ): Float {

        val dx = targetX - playerX
        val dy = targetY - playerY

        return sqrt(dx * dx + dy * dy)
    }

    // 根据距离预测按压时间
    fun calculatePressTime(
        distance: Float,
        factor: Float
    ): Long {

        return (distance * factor)
            .toLong()
            .coerceIn(100L, 2000L)
    }
}
