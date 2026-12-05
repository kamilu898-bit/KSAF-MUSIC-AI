package com.ksaf.musicai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val black = Color.rgb(12, 12, 12)
        val green = Color.rgb(0, 230, 118)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 40, 24, 24)
            setBackgroundColor(black)
        }

        val title = TextView(this).apply {
            text = "KSAF MUSIC AI"
            textSize = 28f
            setTextColor(green)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Create music with your imagination"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val prompt = EditText(this).apply {
            hint = "Describe the song you want to create..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            minLines = 4
            setPadding(16, 16, 16, 16)
        }

        val generate = Button(this).apply {
            text = "GENERATE MUSIC"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "AI music generation will be connected later.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        val record = Button(this).apply {
            text = "RECORD MY VOICE"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Voice recording will be added next.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val player = TextView(this).apply {
            text = "♫ YOUR MUSIC PLAYER"
            textSize = 20f
            setTextColor(green)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(Space(this), LinearLayout.LayoutParams(1, 35))
        layout.addView(prompt)
        layout.addView(generate)
        layout.addView(record)
        layout.addView(Space(this), LinearLayout.LayoutParams(1, 35))
        layout.addView(player)

        setContentView(layout)
    }
}
