package com.example.booknest_02

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class Page6Activity : AppCompatActivity() {

    companion object {
        private const val TAG = "Page6Activity"
    }

    private lateinit var onBackPressedCallback: OnBackPressedCallback

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page6)
        Log.d(TAG, "Activity created")

        setupBackPressCallback()

        // Find the continue button and set click listener
        val continueButton = findViewById<Button>(R.id.continueAgeButton)
        continueButton.setOnClickListener {
            Log.d(TAG, "Continue button clicked - navigating to Page7")
            navigateToPage7()
        }
    }

    private fun setupBackPressCallback() {
        onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                Log.d(TAG, "Back pressed - returning to Page5")
                finish()
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
            }
        }
        onBackPressedDispatcher.addCallback(this, onBackPressedCallback)
    }

    private fun navigateToPage7() {
        try {
            val intent = Intent(this, Page7Activity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        } catch (e: Exception) {
            Log.e(TAG, "Navigation to Page7 failed", e)
            Toast.makeText(this, "Failed to open next page", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Activity destroyed")
        onBackPressedCallback.remove()
    }
}