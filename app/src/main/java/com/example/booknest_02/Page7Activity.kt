package com.example.booknest_02

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class Page7Activity : AppCompatActivity() {

    companion object {
        private const val TAG = "Page7Activity"
        const val BOOK_ATLAS_COMPLEX = "book_atlas_complex"
    }

    private lateinit var onBackPressedCallback: OnBackPressedCallback
    private lateinit var page7Image: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page7)
        Log.d(TAG, "Activity created")

        // Initialize views
        page7Image = findViewById(R.id.page7Image)

        setupBackPressCallback()
        setupImageClickListener()
    }

    private fun setupBackPressCallback() {
        onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                Log.d(TAG, "Back pressed - finishing activity")
                finishWithAnimation()
            }
        }
        onBackPressedDispatcher.addCallback(this, onBackPressedCallback)
    }

    private fun setupImageClickListener() {
        page7Image.setOnClickListener {
            Log.d(TAG, "Image clicked - navigating to Page8")
            navigateToPage08(BOOK_ATLAS_COMPLEX)
        }
    }

    private fun navigateToPage08(bookId: String) {
        try {
            Intent( this, Page08Activity::class.java).apply {
                putExtra(Page08Activity.EXTRA_BOOK_ID, bookId)
                startActivity(this)
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to navigate to Page8", e)
            Toast.makeText(this, "Error opening book details", Toast.LENGTH_SHORT).show()
        }
    }

    private fun finishWithAnimation() {
        finish()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }

    override fun onDestroy() {
        super.onDestroy()
        onBackPressedCallback.remove()
    }
}