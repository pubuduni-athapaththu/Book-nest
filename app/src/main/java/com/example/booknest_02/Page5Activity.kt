package com.example.booknest_02

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class Page5Activity : AppCompatActivity() {
    private val TAG = "Page5Activity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page5)
        Log.d(TAG, "Activity created")

        ensureRecentsDirectoryExists()

        findViewById<Button>(R.id.skipButton).setOnClickListener {
            Log.d(TAG, "Skip button clicked")
            navigateToPage7()
        }

        findViewById<Button>(R.id.continueButton).setOnClickListener {
            Log.d(TAG, "Continue button clicked")
            navigateToPage6()
        }
    }

    private fun ensureRecentsDirectoryExists() {
        File(filesDir, "recents").mkdirs()
    }

    private fun navigateToPage6() {
        try {
            val intent = Intent(this, Page6Activity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        } catch (e: Exception) {
            Log.e(TAG, "Error navigating to Page6", e)
            Toast.makeText(this, "Error opening next page", Toast.LENGTH_SHORT).show()
        }
    }

    private fun navigateToPage7() {
        try {
            val intent = Intent(this, Page7Activity::class.java)
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            Log.e(TAG, "Error navigating to Page7", e)
            Toast.makeText(this, "Error opening page", Toast.LENGTH_SHORT).show()
        }
    }
}