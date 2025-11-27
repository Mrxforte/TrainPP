package com.example.train.screens

import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.train.R
import com.example.train.databinding.ActivityQuizScreenBinding
import com.example.train.models.QuizModel

class QuizScreen : AppCompatActivity() {
    private lateinit var binding: ActivityQuizScreenBinding
    private var myList = arrayListOf<QuizModel>()
    private var index = 0
    private var selectedAnswer = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityQuizScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        loadData()
        loadQuizData()
        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Radio group listener
        binding.radioGroup1.setOnCheckedChangeListener { group, checkedId ->
            selectedAnswer = when (checkedId) {
                R.id.radioButton1 -> binding.radioButton1.text.toString()
                R.id.radioButton2 -> binding.radioButton2.text.toString()
                R.id.radioButton3 -> binding.radioButton3.text.toString()
                R.id.radioButton4 -> binding.radioButton4.text.toString()
                else -> ""
            }
        }

        // Next button listener
        binding.button.setOnClickListener {
            checkAnswerAndProceed()
        }
    }

    private fun checkAnswerAndProceed() {
        if (selectedAnswer.isEmpty()) {
            Toast.makeText(this, "Please select an answer!", Toast.LENGTH_SHORT).show()
            return
        }

        val currentQuiz = myList[index]
        if (selectedAnswer == currentQuiz.answer) {
            Toast.makeText(this, "Correct! Well done!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Wrong! The correct answer is: ${currentQuiz.answer}", Toast.LENGTH_LONG).show()
        }

        // Move to next question after a short delay
        binding.root.postDelayed({
            moveToNextQuestion()
        }, 1500)
    }

    private fun moveToNextQuestion() {
        index++
        if (index < myList.size) {
            loadQuizData()
            resetRadioGroup()
        } else {
            Toast.makeText(this, "Quiz completed!", Toast.LENGTH_LONG).show()
            // You can add logic here to show results or finish the quiz
            finish()
        }
    }

    private fun resetRadioGroup() {
        binding.radioGroup1.clearCheck()
        selectedAnswer = ""
    }

    fun loadQuizData() {
        val quizModel = myList[index]
        binding.textView.text = quizModel.quiz
        binding.radioButton1.text = quizModel.variant1
        binding.radioButton2.text = quizModel.variant2
        binding.radioButton3.text = quizModel.variant3
        binding.radioButton4.text = quizModel.variant4

        // Update question counter
    }

    fun loadData() {
        myList.clear()
        myList.add(QuizModel("What is your name?", "Azamat", "Oybek", "Doniyor", "Ulmas", "Azamat"))
        myList.add(QuizModel("What is your age?", "30", "20", "44", "33", "30"))
        myList.add(
            QuizModel(
                "What is your job?",
                "Builder",
                "Teacher",
                "Android Developer",
                "Worker",
                "Android Developer"
            )
        )
        myList.add(
            QuizModel(
                "What is your nationality?",
                "Uzbek",
                "Russian",
                "Belarusian",
                "English",
                "Uzbek"
            )
        )
    }
}