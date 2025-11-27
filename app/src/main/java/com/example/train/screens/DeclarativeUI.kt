package com.example.train.screens

import android.app.ActionBar
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.train.R

class DeclarativeUI : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        init linear layout
        val linearLayout = LinearLayout(this).apply {
            val layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
            )
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.GRAY)
        }

//        init button
        val button = Button(this).apply {
            text = "Hello  Declarative ui"
            textSize = 20f
            setOnClickListener {
                Log.d("Tag", "Button press is working correctly")
                Toast.makeText(this@DeclarativeUI, "This is button is pressed", Toast.LENGTH_LONG)
                    .show()
            }
        }
        linearLayout.addView(button)
        setContentView(linearLayout)
    }
}


