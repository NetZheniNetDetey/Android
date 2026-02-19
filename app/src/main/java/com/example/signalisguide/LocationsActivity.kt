package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LocationsActivity : AppCompatActivity() {

    private lateinit var penrose512Button: Button
    private lateinit var sierpinskiButton: Button
    private lateinit var nowhereButton: Button
    private lateinit var rotfrontButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_locations)

        penrose512Button = findViewById(R.id.penrose_button)
        sierpinskiButton = findViewById(R.id.sierpinski_button)
        nowhereButton = findViewById(R.id.nowhere_button)
        rotfrontButton = findViewById(R.id.rotfront_button)

        penrose512Button.setOnClickListener {
            val intent = Intent(this@LocationsActivity, Penrose512Activity::class.java)
            startActivity(intent)
        }

        sierpinskiButton.setOnClickListener {
            val intent = Intent(this@LocationsActivity, SierpinskiActivity::class.java)
            startActivity(intent)
        }

        nowhereButton.setOnClickListener {
            val intent = Intent(this@LocationsActivity, NowhereActivity::class.java)
            startActivity(intent)
        }

        rotfrontButton.setOnClickListener {
            val intent = Intent(this@LocationsActivity, RotfrontSectorActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}