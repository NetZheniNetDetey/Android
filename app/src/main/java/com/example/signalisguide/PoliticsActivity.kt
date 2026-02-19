package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PoliticsActivity : AppCompatActivity() {

    private lateinit var nationButton: ImageButton
    private lateinit var empireButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_politics)

        nationButton = findViewById(R.id.nation_button)
        empireButton = findViewById(R.id.empire_button)

        nationButton.setOnClickListener {
            val intent = Intent(this@PoliticsActivity, NationActivity::class.java)
            startActivity(intent)
        }

        empireButton.setOnClickListener {
            val intent = Intent(this@PoliticsActivity, EmpireActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}