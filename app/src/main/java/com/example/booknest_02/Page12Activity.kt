package com.example.booknest_02

import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class Page12Activity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page12)
        setupBottomNavigation()

        val saveButton = findViewById<Button>(R.id.saveButton)
        saveButton.setOnClickListener {
            Toast.makeText(this, "Personal information saved", Toast.LENGTH_SHORT).show()
            // Add your save logic here
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }
}