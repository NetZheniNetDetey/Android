package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Main_menu : AppCompatActivity() {

    private lateinit var replikasButton: Button
    private lateinit var itemsButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_menu)

        replikasButton = findViewById(R.id.replikas_button)
        itemsButton = findViewById(R.id.items_button)

        replikasButton.setOnClickListener {
            val intent = Intent(this@Main_menu, ReplikasList::class.java)
            startActivity(intent)
        }

        itemsButton.setOnClickListener {
            val intent = Intent(this@Main_menu, ItemsActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}