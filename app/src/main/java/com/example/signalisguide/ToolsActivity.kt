package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ToolsActivity : AppCompatActivity() {

    private lateinit var autoinjectorButton: ImageButton
    private lateinit var flashlightButton: ImageButton
    private lateinit var taserButton: ImageButton
    private lateinit var radioButton: ImageButton
    private lateinit var termitButton: ImageButton
    private lateinit var eideticButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tools)

        autoinjectorButton = findViewById(R.id.autoinjector_button)
        flashlightButton = findViewById(R.id.flashlight_button)
        taserButton = findViewById(R.id.taser_button)
        radioButton = findViewById(R.id.radio_button)
        termitButton = findViewById(R.id.termit_button)
        eideticButton = findViewById(R.id.eidetic_button)

        autoinjectorButton.setOnClickListener {
            val intent = Intent(this@ToolsActivity, AutoinjectorActivity::class.java)
            startActivity(intent)
        }

        flashlightButton.setOnClickListener {
            val intent = Intent(this@ToolsActivity, FlashlightActivity::class.java)
            startActivity(intent)
        }

        taserButton.setOnClickListener {
            val intent = Intent(this@ToolsActivity, TaserActivity::class.java)
            startActivity(intent)
        }

        radioButton.setOnClickListener {
            val intent = Intent(this@ToolsActivity, RadioActivity::class.java)
            startActivity(intent)
        }

        termitButton.setOnClickListener {
            val intent = Intent(this@ToolsActivity, TermitActivity::class.java)
            startActivity(intent)
        }

        eideticButton.setOnClickListener {
            val intent = Intent(this@ToolsActivity, EideticActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}