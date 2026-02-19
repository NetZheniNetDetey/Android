package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class WeaponsListActivity : AppCompatActivity() {

    private lateinit var pistolButton: ImageButton
    private lateinit var shotgunButton: ImageButton
    private lateinit var revolverButton: ImageButton
    private lateinit var flareGunButton: ImageButton
    private lateinit var rifleButton: ImageButton
    private lateinit var submachineGunButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_weapons_list)

        pistolButton = findViewById(R.id.pistol_button)
        shotgunButton = findViewById(R.id.shotgun_button)
        revolverButton = findViewById(R.id.revolver_button)
        flareGunButton = findViewById(R.id.flare_gun_button)
        rifleButton = findViewById(R.id.rifle_button)
        submachineGunButton = findViewById(R.id.submachine_gun_button)

        pistolButton.setOnClickListener {
            val intent = Intent(this@WeaponsListActivity, PistolActivity::class.java)
            startActivity(intent)
        }

        shotgunButton.setOnClickListener {
            val intent = Intent(this@WeaponsListActivity, ShotgunActivity::class.java)
            startActivity(intent)
        }

        revolverButton.setOnClickListener {
            val intent = Intent(this@WeaponsListActivity, RevolverActivity::class.java)
            startActivity(intent)
        }

        flareGunButton.setOnClickListener {
            val intent = Intent(this@WeaponsListActivity, FlareGunActivity::class.java)
            startActivity(intent)
        }

        rifleButton.setOnClickListener {
            val intent = Intent(this@WeaponsListActivity, RifleActivity::class.java)
            startActivity(intent)
        }

        submachineGunButton.setOnClickListener {
            val intent = Intent(this@WeaponsListActivity, SubmachineGunActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}