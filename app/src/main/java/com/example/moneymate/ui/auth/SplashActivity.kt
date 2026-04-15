package com.example.moneymate.ui.auth

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.moneymate.MainActivity
import com.example.moneymate.R
import com.example.moneymate.data.local.UserPreferences

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        val prefs = UserPreferences(this)
        Handler(Looper.getMainLooper()).postDelayed({
            val next = if (prefs.isLoggedIn()) {
                Intent(this, MainActivity::class.java)
            } else {
                Intent(this, OnboardingActivity::class.java)
            }
            startActivity(next)
            finish()
        }, 2000)
    }
}
