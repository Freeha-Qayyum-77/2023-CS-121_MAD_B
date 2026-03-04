package com.example.quiz_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("SCORE", 0)

        val tvResult = findViewById<TextView>(R.id.tvResult)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        val btnRetry = findViewById<Button>(R.id.btnRetry)

        // Display score
        tvResult.text = "Your Score: $score / 5"

        // Feedback message
        tvMessage.text = when (score) {
            5 -> "Excellent! You know your MAD Labs perfectly! 🎉"
            3, 4 -> "Good! A little more practice and you’ll ace it!"
            1, 2 -> "Keep trying! Review the MAD Lab concepts."
            else -> "Oops! Better luck next time!"
        }

        // Retry button logic
        btnRetry.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            startActivity(intent)
            finish() // Clears previous state
        }
    }
}