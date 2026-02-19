package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainMenuActivity : AppCompatActivity() {

    private lateinit var replikasButton: Button
    private lateinit var itemsButton: Button
    private lateinit var worldButton: Button
    private lateinit var geshtaltsButton: Button
    private lateinit var achievementsButton: Button
    private lateinit var endingsButton: Button
    private lateinit var creditsButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_menu)

        replikasButton = findViewById(R.id.replikas_button)
        itemsButton = findViewById(R.id.items_button)
        worldButton = findViewById(R.id.world_button)
        geshtaltsButton = findViewById(R.id.geshtalts_button)
        achievementsButton = findViewById(R.id.achievements_button)
        endingsButton = findViewById(R.id.endings_button)
        creditsButton = findViewById(R.id.credits_button)

        replikasButton.setOnClickListener {
            val intent = Intent(this@MainMenuActivity, ReplikasList::class.java)
            startActivity(intent)
        }

        itemsButton.setOnClickListener {
            val intent = Intent(this@MainMenuActivity, ItemsActivity::class.java)
            startActivity(intent)
        }

        worldButton.setOnClickListener {
            val intent = Intent(this@MainMenuActivity, WorldActivity::class.java)
            startActivity(intent)
        }

        geshtaltsButton.setOnClickListener {
            val intent = Intent(this@MainMenuActivity, GeshtaltsActivity::class.java)
            startActivity(intent)
        }

        achievementsButton.setOnClickListener {
            val intent = Intent(this@MainMenuActivity, AchievementsActivity::class.java)
            startActivity(intent)
        }

        endingsButton.setOnClickListener {
            val intent = Intent(this@MainMenuActivity, EndingsActivity::class.java)
            startActivity(intent)
        }

        creditsButton.setOnClickListener {
            val intent = Intent(this@MainMenuActivity, CreditsActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}