package com.example.train.screens

import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.train.R
import com.example.train.databinding.ActivityAnimationsScreenBinding

class AnimationsScreen : AppCompatActivity() {
    private lateinit var binding: ActivityAnimationsScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAnimationsScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val animation = AnimationUtils.loadAnimation(this, R.anim.cool_animation)
        binding.text1.setOnClickListener {
            binding.text1.startAnimation(animation)
        }
    }
}