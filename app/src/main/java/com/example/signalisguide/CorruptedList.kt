package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CorruptedList : AppCompatActivity() {

    private lateinit var eulrCorruptedButton: ImageButton
    private lateinit var ararCorruptedButton: ImageButton
    private lateinit var mnhrCorruptedButton: ImageButton
    private lateinit var starCorruptedButton: ImageButton
    private lateinit var stcrCorruptedButton: ImageButton
    private lateinit var adlrCorruptedButton: ImageButton
    private lateinit var klbrCorruptedButton: ImageButton
    private lateinit var flkrCorruptedButton: ImageButton
    private lateinit var chimeraButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_corrupted_list)

        eulrCorruptedButton = findViewById(R.id.eulr_corrupted_button)
        ararCorruptedButton = findViewById(R.id.arar_corrupted_button)
        mnhrCorruptedButton = findViewById(R.id.mnhr_corrupted_button)
        starCorruptedButton = findViewById(R.id.star_corrupted_button)
        stcrCorruptedButton = findViewById(R.id.stcr_corrupted_button)
        adlrCorruptedButton = findViewById(R.id.adlr_corrupted_button)
        klbrCorruptedButton = findViewById(R.id.klbr_corrupted_button)
        flkrCorruptedButton = findViewById(R.id.flkr_corrupted_button)
        chimeraButton = findViewById(R.id.chimera_button)

        eulrCorruptedButton.setOnClickListener {
            val intent = Intent(this@CorruptedList, EulrCorruptedActivity::class.java)
            startActivity(intent)
        }

        ararCorruptedButton.setOnClickListener {
            val intent = Intent(this@CorruptedList, ArarCorruptedActivity::class.java)
            startActivity(intent)
        }

        mnhrCorruptedButton.setOnClickListener {
            val intent = Intent(this@CorruptedList, MnhrCorruptedActivity::class.java)
            startActivity(intent)
        }

        starCorruptedButton.setOnClickListener {
            val intent = Intent(this@CorruptedList, StarCorruptedActivity::class.java)
            startActivity(intent)
        }

        stcrCorruptedButton.setOnClickListener {
            val intent = Intent(this@CorruptedList, StcrCorruptedActivity::class.java)
            startActivity(intent)
        }

        adlrCorruptedButton.setOnClickListener {
            val intent = Intent(this@CorruptedList, AdlrCorruptedActivity::class.java)
            startActivity(intent)
        }

        klbrCorruptedButton.setOnClickListener {
            val intent = Intent(this@CorruptedList, KlbrCorruptedActivity::class.java)
            startActivity(intent)
        }

        flkrCorruptedButton.setOnClickListener {
            val intent = Intent(this@CorruptedList, FlkrCorruptedActivity::class.java)
            startActivity(intent)
        }

        chimeraButton.setOnClickListener {
            val intent = Intent(this@CorruptedList, ChimeraActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}