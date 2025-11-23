package com.example.booknest_02

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast

class ProfileActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.page11)

        // Setup bottom navigation (profile button will be highlighted)
        setupBottomNavigation()
        highlightProfileButton()

        // Set click listeners for all profile options
        setupProfileOptions()
    }

    private fun highlightProfileButton() {
        // Highlight the profile button since we're on the profile screen
        findViewById<View>(R.id.nav_profile)?.isSelected = true
    }

    private fun setupProfileOptions() {
        // Personal Info - Navigates to personal info screen
        findViewById<View>(R.id.personalInfoOption)?.setOnClickListener {
            navigateToPersonalInfo()
        }

        // Other option click listeners...
    }

    private fun navigateToPersonalInfo() {
        // Make sure this matches your actual personal info activity class name
        val intent = Intent(this, Page12Activity::class.java) // Changed from PersonalInfoActivity to Page12Activity
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    // ... rest of your ProfileActivity code ...
}
