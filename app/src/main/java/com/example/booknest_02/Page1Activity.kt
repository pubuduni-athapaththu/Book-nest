package com.example.booknest_02  // Changed to match manifest

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class Page1Activity : AppCompatActivity() {  // Renamed to follow conventions
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page1)

        findViewById<Button>(R.id.button).setOnClickListener {
            startActivity(Intent(this, Page2Activity::class.java))
        }
    }
}