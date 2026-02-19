package com.example.signalisguide

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SolarSystemActivity : AppCompatActivity() {

    private lateinit var buyanButton: Button
    private lateinit var vinetaButton: Button
    private lateinit var kitezhButton: Button
    private lateinit var rotfrontButton: Button
    private lateinit var heimatButton: Button
    private lateinit var lengButton: Button
    private lateinit var oortCloudButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_solar_system)

        buyanButton = findViewById(R.id.buyan_button)
        vinetaButton = findViewById(R.id.vineta_button)
        kitezhButton = findViewById(R.id.kitezh_button)
        rotfrontButton = findViewById(R.id.rotfront_button)
        heimatButton = findViewById(R.id.heimat_button)
        lengButton = findViewById(R.id.leng_button)
        oortCloudButton = findViewById(R.id.oort_cloud_button)

        buyanButton.setOnClickListener {
            val intent = Intent(this@SolarSystemActivity, BuyanActivity::class.java)
            startActivity(intent)
        }

        vinetaButton.setOnClickListener {
            val intent = Intent(this@SolarSystemActivity, VinetaActivity::class.java)
            startActivity(intent)
        }

        kitezhButton.setOnClickListener {
            val intent = Intent(this@SolarSystemActivity, KitezhActivity::class.java)
            startActivity(intent)
        }

        rotfrontButton.setOnClickListener {
            val intent = Intent(this@SolarSystemActivity, RotfrontActivity::class.java)
            startActivity(intent)
        }

        heimatButton.setOnClickListener {
            val intent = Intent(this@SolarSystemActivity, HeimatActivity::class.java)
            startActivity(intent)
        }

        lengButton.setOnClickListener {
            val intent = Intent(this@SolarSystemActivity, LengActivity::class.java)
            startActivity(intent)
        }

        oortCloudButton.setOnClickListener {
            val intent = Intent(this@SolarSystemActivity, OortCloudActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}