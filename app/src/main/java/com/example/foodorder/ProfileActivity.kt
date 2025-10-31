package com.example.foodorder

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val navHome = findViewById<TextView>(R.id.navHome)
        val navOrder = findViewById<TextView>(R.id.navOrder)
        val navProfile = findViewById<TextView>(R.id.navProfile)

        val indicatorHome = findViewById<View>(R.id.indicatorHome)
        val indicatorOrder = findViewById<View>(R.id.indicatorOrder)
        val indicatorProfile = findViewById<View>(R.id.indicatorProfile)

        indicatorHome.setBackgroundResource(android.R.color.transparent)
        indicatorOrder.setBackgroundResource(android.R.color.transparent)
        indicatorProfile.setBackgroundResource(R.drawable.nav_active)

        navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        navOrder.setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
            finish()
        }
    }
}
