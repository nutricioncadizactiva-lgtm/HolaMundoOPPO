package com.example.holamundo

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.TextView

class HelloActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        @Suppress("DEPRECATION")
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN or
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            )

        val message = TextView(this).apply {
            text = "HOLA MUNDO"
            setTextColor(Color.WHITE)
            textSize = 32f
            gravity = Gravity.CENTER
            setBackgroundColor(Color.BLACK)
            isClickable = true
            isFocusable = true
            contentDescription = "HOLA MUNDO. Toca para volver"
            setOnClickListener { finish() }
        }
        setContentView(message)
    }
}
