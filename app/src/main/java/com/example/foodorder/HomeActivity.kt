package com.example.foodorder

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.TextView
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val navHome = findViewById<TextView>(R.id.navHome)
        val navOrder = findViewById<TextView>(R.id.navOrder)
        val navProfile = findViewById<TextView>(R.id.navProfile)

        val indicatorHome = findViewById<View>(R.id.indicatorHome)
        val indicatorOrder = findViewById<View>(R.id.indicatorOrder)
        val indicatorProfile = findViewById<View>(R.id.indicatorProfile)

        val rbCombro = findViewById<RadioButton>(R.id.rbCombro)
        val rbBatagor = findViewById<RadioButton>(R.id.rbBatagor)

        indicatorHome.setBackgroundResource(R.drawable.nav_active)
        indicatorOrder.setBackgroundResource(android.R.color.transparent)
        indicatorProfile.setBackgroundResource(android.R.color.transparent)

        navOrder.setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
            finish()
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }
}
