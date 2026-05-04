package com.example.lifehackapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class QuizActivity : AppCompatActivity() {

    companion object {
        data class Question(
            val text: String,
            val isHack: Boolean,
            val explanation: String
        )

        val questions = listOf(
            Question("Putting your phone in rice fixes water damage", false, "Rice doesn't help much; silica gel is better! 📱"),
            Question("Drinking water improves focus", true, "Hydration is fuel for your brain! 💧"),
            Question("Cracking knuckles causes arthritis", false, "It's just gas bubbles popping. 👊"),
            Question("Dark mode saves battery", true, "Saves juice on OLED screens! 🔋"),
            Question("Charging to 100% is always best", false, "80% is the sweet spot for longevity. ⚡️"),
            Question("Bulls are enraged by the color red", false, "They react to movement, not color! 🐂"),
            Question("Wait 30 mins after eating to swim", false, "No scientific evidence for cramps. 🏊‍♂️"),
            Question("Goldfish only have a 3-second memory", false, "They can remember things for months! 🐠"),
            Question("Humans use only 10% of their brains", false, "We use almost every part of it! 🧠"),
            Question("Vitamin C prevents the common cold", false, "It might shorten it, but won't stop it. 🍊")
        )
    }

    var currentIndex = 0
    var score = 0

    lateinit var questionText: TextView
    lateinit var feedbackText: TextView
    lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        questionText = findViewById(R.id.questionText)
        val hackBtn = findViewById<Button>(R.id.hackBtn)
        val mythBtn = findViewById<Button>(R.id.mythBtn)
        val nextBtn = findViewById<Button>(R.id.nextBtn)
        feedbackText = findViewById(R.id.feedbackText)
        progressBar = findViewById(R.id.quizProgress)
        progressBar.max = questions.size

        showQuestion()

        hackBtn.setOnClickListener { checkAnswer(true) }
        mythBtn.setOnClickListener { checkAnswer(false) }

        nextBtn.setOnClickListener {
            currentIndex++
            if (currentIndex < questions.size) {
                showQuestion()
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
            }
        }
    }

    fun showQuestion() {
        questionText.text = questions[currentIndex].text
        feedbackText.text = ""
        progressBar.progress = currentIndex + 1
        
        // Add a nice fade-in animation to the question
        questionText.alpha = 0f
        questionText.animate().alpha(1f).setDuration(500)
    }

    fun checkAnswer(userAnswer: Boolean) {
        val correct = questions[currentIndex].isHack
        if (userAnswer == correct) {
            score++
            feedbackText.text = "Correct! 🎉"
            feedbackText.setTextColor(ContextCompat.getColor(this, R.color.success_green))
        } else {
            feedbackText.text = "Wrong! ❌"
            feedbackText.setTextColor(ContextCompat.getColor(this, R.color.accent_red))
        }
    }
}