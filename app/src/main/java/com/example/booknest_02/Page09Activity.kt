package com.example.booknest_02
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat


class Page09Activity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page9)
        setupBottomNavigation()

        // Initialize views
        val bookCoverImage = findViewById<ImageView>(R.id.bookCoverImage)
        val bookTitle = findViewById<TextView>(R.id.bookTitle)
        val readNowButton = findViewById<Button>(R.id.readNowButton)
        val addToLibraryButton = findViewById<Button>(R.id.addToLibraryButton)

        // Get data passed from Page08Activity
        val title = intent.getStringExtra("BOOK_TITLE") ?: getString(R.string.book_title)
        val coverRes = intent.getIntExtra("BOOK_COVER_RES", R.drawable.fantacy01)

        // Set book data
        bookTitle.text = title
        bookCoverImage.setImageDrawable(ContextCompat.getDrawable(this, coverRes))

        // Set click listeners
        readNowButton.setOnClickListener {
            // Navigate to Page10Activity when "Read Now" is clicked
            val intent = Intent(this, Page10Activity::class.java).apply {
                putExtra("BOOK_TITLE", title)
                putExtra("BOOK_COVER_RES", coverRes)
            }
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        addToLibraryButton.setOnClickListener {
            Toast.makeText(this, "$title added to Library", Toast.LENGTH_SHORT).show()
            // Add to library functionality
        }

        // Set click listener for the book cover image
        bookCoverImage.setOnClickListener {
            // Navigate to Page10Activity when cover image is clicked
            val intent = Intent(this, Page10Activity::class.java).apply {
                putExtra("BOOK_TITLE", title)
                putExtra("BOOK_COVER_RES", coverRes)
            }
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }
}