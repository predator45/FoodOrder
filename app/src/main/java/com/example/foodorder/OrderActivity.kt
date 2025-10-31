package com.example.foodorder

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val navHome = findViewById<TextView>(R.id.navHome)
        val navOrder = findViewById<TextView>(R.id.navOrder)
        val navProfile = findViewById<TextView>(R.id.navProfile)
        val btnKirim = findViewById<Button>(R.id.btnKirimPesanan)

        navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ChooseActivity::class.java))
            finish()
        }

        navOrder.setTextColor(android.graphics.Color.BLUE)

        btnKirim.setOnClickListener {
            startActivity(Intent(this, AddressActivity::class.java))
        }
    }
}
