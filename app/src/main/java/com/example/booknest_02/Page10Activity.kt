package com.example.booknest_02

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat

class Page10Activity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page10)

        // Setup bottom navigation
        setupBottomNavigation()

        // Get book data passed from Page09Activity
        val title = intent.getStringExtra("BOOK_TITLE") ?: getString(R.string.book_title)
        val coverRes = intent.getIntExtra("BOOK_COVER_RES", R.drawable.fantacy01)

        // Set the book title in the reading view
        val bookTitle = findViewById<TextView>(R.id.bookTitle)
        bookTitle.text = title

        // Initialize chapter navigation buttons
        val prevChapterButton = findViewById<Button>(R.id.prevChapterButton)
        val nextChapterButton = findViewById<Button>(R.id.nextChapterButton)

        // Set click listeners for chapter navigation
        prevChapterButton.setOnClickListener {
            Toast.makeText(this, "Previous chapter", Toast.LENGTH_SHORT).show()
            // Add your previous chapter logic here
        }

        nextChapterButton.setOnClickListener {
            Toast.makeText(this, "Next chapter", Toast.LENGTH_SHORT).show()
            // Add your next chapter logic here
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }
}