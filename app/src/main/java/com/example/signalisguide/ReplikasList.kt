package com.example.signalisguide

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ReplikasList : AppCompatActivity() {

    private lateinit var eulrButton: ImageButton
    private lateinit var ararButton: ImageButton
    private lateinit var mnhrButton: ImageButton
    private lateinit var lstrButton: ImageButton
    private lateinit var starButton: ImageButton
    private lateinit var stcrButton: ImageButton
    private lateinit var adlrButton: ImageButton
    private lateinit var klbrButton: ImageButton
    private lateinit var flkrButton: ImageButton
    private lateinit var corrupted: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_replikas_list)

        eulrButton = findViewById(R.id.eulr_button)
        ararButton = findViewById(R.id.arar_button)
        mnhrButton = findViewById(R.id.mnhr_button)
        lstrButton = findViewById(R.id.lstr_button)
        starButton = findViewById(R.id.star_button)
        stcrButton = findViewById(R.id.stcr_button)
        adlrButton = findViewById(R.id.adlr_button)
        klbrButton = findViewById(R.id.klbr_button)
        flkrButton = findViewById(R.id.flkr_button)
        corrupted = findViewById(R.id.corrupted_button)

        eulrButton.setOnClickListener {
            val intent = Intent(this@ReplikasList, EulrActivity::class.java)
            startActivity(intent)
        }

        ararButton.setOnClickListener {
            val intent = Intent(this@ReplikasList, ArarActivity::class.java)
            startActivity(intent)
        }

        mnhrButton.setOnClickListener {
            val intent = Intent(this@ReplikasList, MnhrActivity::class.java)
            startActivity(intent)
        }

        lstrButton.setOnClickListener {
            val intent = Intent(this@ReplikasList, LstrActivity::class.java)
            startActivity(intent)
        }

        starButton.setOnClickListener {
            val intent = Intent(this@ReplikasList, StarActivity::class.java)
            startActivity(intent)
        }

        stcrButton.setOnClickListener {
            val intent = Intent(this@ReplikasList, StcrActivity::class.java)
            startActivity(intent)
        }

        adlrButton.setOnClickListener {
            val intent = Intent(this@ReplikasList, AdlrActivity::class.java)
            startActivity(intent)
        }

        klbrButton.setOnClickListener {
            val intent = Intent(this@ReplikasList, KlbrActivity::class.java)
            startActivity(intent)
        }

        flkrButton.setOnClickListener {
            val intent = Intent(this@ReplikasList, FlkrActivity::class.java)
            startActivity(intent)
        }

        corrupted.setOnClickListener {
            val intent = Intent(this@ReplikasList, CorruptedList::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.replikas)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}