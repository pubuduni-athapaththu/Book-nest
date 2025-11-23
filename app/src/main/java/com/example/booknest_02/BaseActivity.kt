package com.example.booknest_02

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

abstract class BaseActivity : AppCompatActivity() {

    // Track current activity for navigation highlights
    protected var currentActivity: Class<*>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        currentActivity = this.javaClass
    }

    protected open fun setupBottomNavigation() {
        highlightCurrentTab()
        setupNavigationClickListeners()
    }

    private fun setupNavigationClickListeners() {
        // Home Button
        findViewById<View>(R.id.nav_home)?.setOnClickListener {
            if (shouldNavigate(MainActivity::class.java)) {
                navigateTo(MainActivity::class.java)
            }
        }

        // Library Button - Updated to handle both Library and About
        findViewById<View>(R.id.nav_library)?.setOnClickListener {
            val target = if (this is AboutActivity) {
                AboutActivity::class.java
            } else {
                LibraryActivity::class.java
            }

            if (shouldNavigate(target)) {
                navigateTo(target)
            }
        }

        // Profile Button
        findViewById<View>(R.id.nav_profile)?.setOnClickListener {
            if (shouldNavigate(ProfileActivity::class.java)) {
                navigateTo(ProfileActivity::class.java)
            }
        }
    }

    private fun shouldNavigate(targetActivity: Class<*>): Boolean {
        return currentActivity != targetActivity
    }

    protected open fun highlightCurrentTab() {
        // Handle highlighting for AboutActivity as well
        findViewById<View>(R.id.nav_home)?.isSelected =
            currentActivity == MainActivity::class.java

        findViewById<View>(R.id.nav_library)?.isSelected =
            currentActivity == LibraryActivity::class.java ||
                    currentActivity == AboutActivity::class.java

        findViewById<View>(R.id.nav_profile)?.isSelected =
            currentActivity == ProfileActivity::class.java
    }

    protected open fun navigateTo(targetActivity: Class<*>) {
        startActivity(Intent(this, targetActivity).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        })
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    protected open fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun onBackPressed() {
        super.onBackPressed()
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }
}