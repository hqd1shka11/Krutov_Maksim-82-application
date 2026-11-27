package com.example.krutovmaksim

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvResultText = findViewById<TextView>(R.id.tvResultText)
        val tvBigResult = findViewById<TextView>(R.id.tvBigResult)

        val maxLimit = intent.getIntExtra("MAX_LIMIT", 1)

        tvResultText.text = "Это случайное число между 0 и $maxLimit"

        val randomNumber = Random.nextInt(0, maxLimit + 1)
        tvBigResult.text = randomNumber.toString()
    }
}