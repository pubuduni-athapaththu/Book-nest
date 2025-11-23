package com.example.booknest_02

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat

class AboutActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)
        setupBottomNavigation()
        updateNavigationAppearance()
    }

    private fun updateNavigationAppearance() {
        val homeIcon = findViewById<ImageView>(R.id.nav_home_icon)
        val homeText = findViewById<TextView>(R.id.nav_home_text)
        val libraryIcon = findViewById<ImageView>(R.id.nav_library_icon)
        val libraryText = findViewById<TextView>(R.id.nav_library_text)
        val profileIcon = findViewById<ImageView>(R.id.nav_profile_icon)
        val profileText = findViewById<TextView>(R.id.nav_profile_text)

        // Use your app's colors or default ones
        val unselectedColor = ContextCompat.getColor(this, android.R.color.darker_gray)
        val selectedColor = ContextCompat.getColor(this, android.R.color.white)

        // Highlight the library/about tab
        homeIcon?.setColorFilter(unselectedColor)
        homeText?.setTextColor(unselectedColor)
        profileIcon?.setColorFilter(unselectedColor)
        profileText?.setTextColor(unselectedColor)

        libraryIcon?.setColorFilter(selectedColor)
        libraryText?.setTextColor(selectedColor)
    }
}