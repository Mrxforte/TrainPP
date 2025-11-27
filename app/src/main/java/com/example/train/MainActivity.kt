package com.example.train

import android.content.Intent
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.train.databinding.ActivityMainBinding
import com.example.train.screens.AnimationsScreen
import com.example.train.screens.DeclarativeUI
import com.example.train.screens.QuizScreen
import com.example.train.screens.RandomImageScreen

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        registerForContextMenu(binding.root)

        randomImg()
    }

    private fun randomImg() {
        Glide.with(this@MainActivity)
            .load("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSxHjyzLttZEW9otRjnVRQX2aDZfOWAHIHO0g&s")
            .into(binding.img)
    }

//    Simple options menu

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.simple_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        var id = item.itemId
        if (id == R.id.randomImage) {
            val intent = Intent(this@MainActivity, RandomImageScreen::class.java)
            startActivity(intent)
        } else if (id == R.id.quizScreen) {
            val intent = Intent(this@MainActivity, QuizScreen::class.java)
            startActivity(intent)
        } else if (id == R.id.declarativeUI) {
            val intent = Intent(this@MainActivity, DeclarativeUI::class.java)
            startActivity(intent)
        } else if (id == R.id.animations) {
            val intent = Intent(this@MainActivity, AnimationsScreen::class.java)
            startActivity(intent)
        }
        return super.onOptionsItemSelected(item)
    }


//    Simple context menu

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.simple_menu, menu)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.randomImage -> {
                Toast.makeText(this, "Random img screen is selected", Toast.LENGTH_LONG).show()
            }

            R.id.quizScreen -> {
                Toast.makeText(this, "Quiz screen is selected", Toast.LENGTH_LONG).show()
            }

            R.id.animations -> {
                Toast.makeText(this, "Animations screen is selected", Toast.LENGTH_LONG).show()
            }

            R.id.declarativeUI -> {
                Toast.makeText(this, "Declarative ui screen is selected", Toast.LENGTH_LONG).show()
            }
        }
        return super.onContextItemSelected(item)
    }
}