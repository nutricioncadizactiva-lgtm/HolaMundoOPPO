package com.example.holamundo

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        applyImmersiveMode()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.BLACK)
            setPadding(dp(24), dp(24), dp(24), dp(24))
        }

        val play = makeButton("▶").apply {
            textSize = 32f
            contentDescription = "Abrir Hola Mundo"
            setOnClickListener { startActivity(Intent(this@MainActivity, HelloActivity::class.java)) }
        }
        val close = makeButton("CERRAR").apply {
            textSize = 20f
            contentDescription = "Cerrar aplicación"
            setOnClickListener { finishAffinity() }
        }

        root.addView(play, buttonLayoutParams())
        root.addView(close, buttonLayoutParams().apply { topMargin = dp(24) })
        setContentView(root)
    }

    private fun makeButton(label: String) = Button(this).apply {
        text = label
        setTextColor(Color.WHITE)
        typeface = Typeface.DEFAULT_BOLD
        isAllCaps = false
        gravity = Gravity.CENTER
        minHeight = 0
        minimumHeight = 0
        stateListAnimator = null
        background = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            setColor(Color.BLACK)
            setStroke(dp(2), Color.WHITE)
            cornerRadius = dp(3).toFloat()
        }
    }

    private fun buttonLayoutParams() = LinearLayout.LayoutParams(dp(220), dp(72))
    private fun dp(value: Int): Int = (value * resources.displayMetrics.density + 0.5f).toInt()

    @Suppress("DEPRECATION")
    private fun applyImmersiveMode() {
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN or
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            )
    }
}
