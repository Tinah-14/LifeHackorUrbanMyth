package com.example.lifehackorurbanmyth

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val score = intent.getIntExtra("score", 0)
        val scoreText = findViewById<TextView>(R.id.scoreText)

        val total = intent.getIntExtra("total", 0)
        val messageText = findViewById<TextView>(R.id.messageText)

        scoreText.text = "Your score: $score/$total"
        messageText.text = if (score >= total / 2) "You did great!" else "You can do better"


}