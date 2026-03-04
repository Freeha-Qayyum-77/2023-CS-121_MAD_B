package com.example.quiz_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

data class Question(
    val correctOptionIndex: Int
)

class QuizActivity : AppCompatActivity() {

    // Correct answers (0-based index)
    private val questions = listOf(
        Question(2), // Q1 → q1c
        Question(2), // Q2 → q2c
        Question(3), // Q3 → q3d
        Question(3), // Q4 → q4d
        Question(2)  // Q5 → q5c
    )

    private val radioGroupIds = listOf(
        R.id.q1Group,
        R.id.q2Group,
        R.id.q3Group,
        R.id.q4Group,
        R.id.q5Group
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {

            var score = 0

            for (i in questions.indices) {

                val radioGroup = findViewById<RadioGroup>(radioGroupIds[i])
                val selectedId = radioGroup.checkedRadioButtonId

                if (selectedId != -1) {
                    val selectedIndex =
                        radioGroup.indexOfChild(findViewById<RadioButton>(selectedId))

                    if (selectedIndex == questions[i].correctOptionIndex) {
                        score++
                    }
                }
            }

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("SCORE", score)
            startActivity(intent)
            finish()
        }
    }
}