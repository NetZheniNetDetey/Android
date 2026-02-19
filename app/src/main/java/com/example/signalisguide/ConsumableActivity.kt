package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ConsumableActivity : AppCompatActivity() {

    private lateinit var repairPatchButton: ImageButton
    private lateinit var repairSprayButton: ImageButton
    private lateinit var repairSprayPlusButton: ImageButton
    private lateinit var autoinjectorButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_consumable)

        repairPatchButton = findViewById(R.id.patch_button)
        repairSprayButton = findViewById(R.id.spray_button)
        repairSprayPlusButton = findViewById(R.id.spray_plus_button)
        autoinjectorButton = findViewById(R.id.autoinjector_button)

        repairPatchButton.setOnClickListener {
            val intent = Intent(this@ConsumableActivity, RepairPatchActivity::class.java)
            startActivity(intent)
        }

        repairSprayButton.setOnClickListener {
            val intent = Intent(this@ConsumableActivity, RepairSprayActivity::class.java)
            startActivity(intent)
        }

        repairSprayPlusButton.setOnClickListener {
            val intent = Intent(this@ConsumableActivity, RepairSprayPlusActivity::class.java)
            startActivity(intent)
        }

        autoinjectorButton.setOnClickListener {
            val intent = Intent(this@ConsumableActivity, AutoinjectorActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}