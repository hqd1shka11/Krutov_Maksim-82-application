package com.example.krutovmaksim

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RandomActivity : AppCompatActivity() {
    private var maxNumber = 0 // Студент хранит состояние просто в переменной

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_random)

        val tvNumber = findViewById<TextView>(R.id.tvCurrentNumber)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val btnGetRandom = findViewById<Button>(R.id.btnGetRandom)

        btnPlus.setOnClickListener {
            maxNumber++
            tvNumber.text = maxNumber.toString()
        }

        btnMinus.setOnClickListener {
            if (maxNumber > 0) { // Чтобы не уйти в минус
                maxNumber--
                tvNumber.text = maxNumber.toString()
            }
        }

        btnGetRandom.setOnClickListener {
            if (maxNumber == 0) {
                tvNumber.text = "Сначала добавь上限 (нажми +)"
            } else {
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("MAX_LIMIT", maxNumber)
                startActivity(intent)
            }
        }
    }
}