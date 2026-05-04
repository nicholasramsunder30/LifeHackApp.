package com.example.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.text.Html
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.text.HtmlCompat

class ScoreActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val scoreText = findViewById<TextView>(R.id.scoreText)
        val feedback = findViewById<TextView>(R.id.finalFeedback)
        val reviewBtn = findViewById<Button>(R.id.reviewBtn)
        val reviewOutput = findViewById<TextView>(R.id.reviewOutput)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)

        scoreText.text = "$score / $total"
        scoreText.animate().scaleX(1.2f).scaleY(1.2f).setDuration(500).withEndAction {
            scoreText.animate().scaleX(1.0f).scaleY(1.0f).setDuration(500)
        }

        if (score == total) {
            feedback.text = "PERFECT! 👑"
            feedback.setTextColor(ContextCompat.getColor(this, R.color.success_green))
        } else if (score >= 3) {
            feedback.text = "Master Hacker! 🚀"
            feedback.setTextColor(ContextCompat.getColor(this, R.color.primary_blue))
        } else {
            feedback.text = "Keep Practising! 💪"
            feedback.setTextColor(ContextCompat.getColor(this, R.color.accent_red))
        }

        val playAgainBtn = findViewById<Button>(R.id.playAgainBtn)
        playAgainBtn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }

        reviewBtn.setOnClickListener {
            val reviewText = StringBuilder()
            QuizActivity.questions.forEachIndexed { index, question ->
                val type = if (question.isHack) "HACK" else "MYTH"
                val color = if (question.isHack) "#388E3C" else "#D32F2F"
                val icon = if (question.isHack) "✅" else "❌"

                reviewText.append("<div style='margin-bottom:16px;'>")
                reviewText.append("<b>${index + 1}. ${question.text}</b><br/>")
                reviewText.append("<font color='$color'><b>$icon $type</b></font><br/>")
                reviewText.append("<small>${question.explanation}</small><br/>")
                reviewText.append("</div><br/>")
            }
            reviewOutput.text = HtmlCompat.fromHtml(reviewText.toString(), HtmlCompat.FROM_HTML_MODE_LEGACY)
            reviewBtn.visibility = View.GONE
        }
    }
}