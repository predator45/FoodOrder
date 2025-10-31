package com.example.foodorder

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AddressActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_address)

        findViewById<Button>(R.id.btnKirimAlamat).setOnClickListener {
            startActivity(Intent(this, ConfirmActivity::class.java))
            finish()
        }
    }
}
