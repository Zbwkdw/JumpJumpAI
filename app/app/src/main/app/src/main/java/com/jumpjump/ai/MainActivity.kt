package com.jumpjump.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(40, 40, 40, 40)
        }

        val title = TextView(this).apply {
            text = "JumpJump AI"
            textSize = 30f
            setTextColor(Color.BLACK)
        }

        val status = TextView(this).apply {
            text = "AI 辅助系统已启动"
            textSize = 18f
        }

        val button = Button(this).apply {
            text = "启动自动跳跃"
            setOnClickListener {
                status.text = "等待识别模块..."
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
