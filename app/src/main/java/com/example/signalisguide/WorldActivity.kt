package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class WorldActivity : AppCompatActivity() {

    private lateinit var locationsButton: Button
    private lateinit var solarSystemButton: Button
    private lateinit var politicsButton: Button
    private lateinit var bioresonanceButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_world)

        locationsButton = findViewById(R.id.locations_button)
        solarSystemButton = findViewById(R.id.solar_system_button)
        politicsButton = findViewById(R.id.politics_button)
        bioresonanceButton = findViewById(R.id.bioresonance_button)

        locationsButton.setOnClickListener {
            val intent = Intent(this@WorldActivity, LocationsActivity::class.java)
            startActivity(intent)
        }

        solarSystemButton.setOnClickListener {
            val intent = Intent(this@WorldActivity, SolarSystemActivity::class.java)
            startActivity(intent)
        }

        politicsButton.setOnClickListener {
            val intent = Intent(this@WorldActivity, PoliticsActivity::class.java)
            startActivity(intent)
        }

        bioresonanceButton.setOnClickListener {
            val intent = Intent(this@WorldActivity, BioresonanceActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}