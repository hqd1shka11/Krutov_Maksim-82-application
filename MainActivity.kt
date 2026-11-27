package com.example.krutovmaksim

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val btnProfile = findViewById<Button>(R.id.btnProfile)
        val btnMedia = findViewById<Button>(R.id.btnMedia)
        val btnRandom = findViewById<Button>(R.id.btnRandom)
        val btnExit = findViewById<Button>(R.id.btnExit)

        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        btnMedia.setOnClickListener {
            startActivity(Intent(this, MediaActivity::class.java))
        }

        btnRandom.setOnClickListener {
            startActivity(Intent(this, RandomActivity::class.java))
        }

        btnExit.setOnClickListener {
            finishAffinity()
        }
    }
}