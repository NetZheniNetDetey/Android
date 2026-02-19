package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

private lateinit var consumablesButton: Button
private lateinit var weaponsButton: Button
private lateinit var toolsButton: Button

class ItemsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_items)

        consumablesButton = findViewById(R.id.consumables_button)
        weaponsButton = findViewById(R.id.weapons_button)
        toolsButton = findViewById(R.id.tools_button)

        consumablesButton.setOnClickListener {
            val intent = Intent(this@ItemsActivity, ConsumableActivity::class.java)
            startActivity(intent)
        }

        weaponsButton.setOnClickListener {
            val intent = Intent(this@ItemsActivity, WeaponsListActivity::class.java)
            startActivity(intent)
        }

        toolsButton.setOnClickListener {
            val intent = Intent(this@ItemsActivity, ToolsActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}