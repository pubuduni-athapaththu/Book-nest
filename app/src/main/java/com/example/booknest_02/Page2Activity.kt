package com.example.booknest_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class Page2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page2)

        // Initialize buttons
        val createAccountButton: Button = findViewById(R.id.createAccount)
        val haveAccountButton: Button = findViewById(R.id.haveAccount)

        // Create Account -> Page 3
        createAccountButton.setOnClickListener {
            startActivity(Intent(this, Page3Activity::class.java))
        }

        // Have Account -> Page 4 (Login)
        haveAccountButton.setOnClickListener {
            startActivity(Intent(this, Page4Activity::class.java))
        }

        // Initialize other button if needed
        val continueWithGoogleButton: Button = findViewById(R.id.continueWithGoogle)
    }
}