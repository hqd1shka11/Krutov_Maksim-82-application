package com.example.krutovmaksim

import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MediaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_media)

        val btnPlay = findViewById<Button>(R.id.btnPlay)
        val btnPause = findViewById<Button>(R.id.btnPause)
        val btnStop = findViewById<Button>(R.id.btnStop)
        val seekBar = findViewById<SeekBar>(R.id.seekBar)

        btnPlay.setOnClickListener { Toast.makeText(this, "Играет музыка...", Toast.LENGTH_SHORT).show() }
        btnPause.setOnClickListener { Toast.makeText(this, "Пауза", Toast.LENGTH_SHORT).show() }
        btnStop.setOnClickListener {
            Toast.makeText(this, "Остановлено", Toast.LENGTH_SHORT).show()
            seekBar.progress = 0
        }
    }
}