package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GeshtaltsActivity : AppCompatActivity() {

    private lateinit var alinaButton: ImageButton
    private lateinit var arianeButton: ImageButton
    private lateinit var isaButton: ImageButton
    private lateinit var erikaButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_geshtalts)

        alinaButton = findViewById(R.id.alina_button)
        arianeButton = findViewById(R.id.ariane_button)
        isaButton = findViewById(R.id.isa_button)
        erikaButton = findViewById(R.id.erika_button)

        alinaButton.setOnClickListener {
            val intent = Intent(this@GeshtaltsActivity, AlinaActivity::class.java)
            startActivity(intent)
        }

        arianeButton.setOnClickListener {
            val intent = Intent(this@GeshtaltsActivity, ArianeActivity::class.java)
            startActivity(intent)
        }

        isaButton.setOnClickListener {
            val intent = Intent(this@GeshtaltsActivity, IsaActivity::class.java)
            startActivity(intent)
        }

        erikaButton.setOnClickListener {
            val intent = Intent(this@GeshtaltsActivity, ErikaActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}