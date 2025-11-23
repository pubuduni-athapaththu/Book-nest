package com.example.booknest_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class Page4Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page4)

        val loginButton: Button = findViewById(R.id.button2)
        loginButton.setOnClickListener {
            // Navigate to Page 5 after successful login
            startActivity(Intent(this, Page5Activity::class.java))
            finish() // Optional: removes Page4 from back stack
        }
    }
}