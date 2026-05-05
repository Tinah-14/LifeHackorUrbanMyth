package com.example.lifehackorurbanmyth

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuizActivity : AppCompatActivity() {
    private val hacks = listOf(
        Hack(statement = "A penny dropped from a tall building can kill someone instantly", isTrue = false,
            explanation = "Due to air resistance, a falling penny does not reach enough speed to cause fatal injury")
        Hack(statement = "Using headphones at maximum volume for long periods can damage hearing", isTrue = true,
            explanation = "Louds sounds over time can cause hearing loss")
        Hack(statement = "Lightning never strikes the same place twice", isTrue = false,
            explanation = "Lightning can strike twice, especially tall structures")
        Hack(statement = "Writing down goals increases the chance of achieving them", isTrue = true,
            explanation = "Writing goals down helps people stay focused and on track")

}
    private var currentHackIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val questionText = findViewById<TextView>(R.id.questionText)
        val trueButton = findViewById<Button>(R.id.trueButton)
        val falseButton = findViewById<Button>(R.id.falseButton)
        val feedbackText = findViewById<TextView>(R.id.feedbackText)
        val nextButton = findViewById<Button>(R.id.nextButton)

        // Set up the initial question
        loadQuestion(questionText, feedbackText)

        trueButton.setOnClickListener {
            checkAnswer(true, feedbackText)
        }

        falseButton.setOnClickListener {
            checkAnswer(false, feedbackText)
        }
        nextButton.setOnClickListener {
            currentHackIndex++
            if (currentHackIndex < hacks.size) {
                loadQuestion(questionText, feedbackText)
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                startActivity(intent)
                finish()
            }
        }
        }






