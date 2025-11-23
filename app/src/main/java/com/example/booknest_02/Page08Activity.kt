package com.example.booknest_02

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView

class Page08Activity : BaseActivity() {
    companion object {
        const val EXTRA_BOOK_ID = "book_id"
    }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page8)
        setupBottomNavigation()

        // Get reference to the image view - make sure this ID exists in page08.xml
        val atlasComplexImage = findViewById<ImageView>(R.id.atlasComplexImage)

        // Set click listener to navigate to Page09Activity
        atlasComplexImage.setOnClickListener {
            // Navigate to Page09Activity with book details
            val intent = Intent(this, Page09Activity::class.java).apply {
                // You can pass book data if needed
                putExtra("BOOK_TITLE", getString(R.string.atlas_complex))
                putExtra("BOOK_COVER_RES", R.drawable.fantacy01)
            }
            startActivity(intent)
            // Use the new ActivityOptions for transitions
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}