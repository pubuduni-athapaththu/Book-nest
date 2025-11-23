package com.example.booknest_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class Page3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page3)

        val signUpButton: Button = findViewById(R.id.signUpButton)
        signUpButton.setOnClickListener {
            // Navigate to Page 5 after successful sign up
            startActivity(Intent(this, Page5Activity::class.java))
            finish() // Optional: removes Page3 from back stack
        }
    }
}