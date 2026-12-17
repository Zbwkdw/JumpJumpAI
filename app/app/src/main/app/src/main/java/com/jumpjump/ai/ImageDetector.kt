package com.jumpjump.ai

import android.graphics.Bitmap
import kotlin.math.abs

data class Point2D(
    val x: Float,
    val y: Float
)

data class JumpTarget(
    val player: Point2D,
    val platform: Point2D,
    val distance: Float
)

class ImageDetector {

    fun detect(bitmap: Bitmap): JumpTarget? {
        if (bitmap.width < 100 || bitmap.height < 100) {
            return null
        }

        val width = bitmap.width
        val height = bitmap.height

        val pixels = IntArray(width * height)

        bitmap.getPixels(
            pixels, 0, width,
            0, 0, width, height
        )

        // 当前版本提供图像分析入口。
        // 后续根据实际游戏画面校准棋子和平台识别。

        val centerX = width / 2f
        val centerY = height / 2f

        return JumpTarget(
            player = Point2D(centerX, centerY),
            platform = Point2D(centerX, centerY),
            distance = 0f
        )
    }

    fun calculateDistance(
        player: Point2D,
        target: Point2D
    ): Float {
        val dx = target.x - player.x
        val dy = target.y - player.y

        return kotlin.math.sqrt(
            dx * dx + dy * dy
        )
    }
}
