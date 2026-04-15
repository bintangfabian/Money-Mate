package com.example.moneymate.data.local

import android.content.Context
import android.content.SharedPreferences

data class User(
    val name: String = "",
    val email: String = "",
    val phone: String = ""
)

class UserPreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveUser(name: String, email: String, phone: String) {
        prefs.edit()
            .putString(KEY_NAME, name)
            .putString(KEY_EMAIL, email)
            .putString(KEY_PHONE, phone)
            .apply()
    }

    fun getUser(): User = User(
        name = prefs.getString(KEY_NAME, "") ?: "",
        email = prefs.getString(KEY_EMAIL, "") ?: "",
        phone = prefs.getString(KEY_PHONE, "") ?: ""
    )

    fun setLoggedIn(value: Boolean) {
        prefs.edit().putBoolean(KEY_LOGGED_IN, value).apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_LOGGED_IN, false)

    fun clearUser() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREF_NAME = "moneymate_prefs"
        private const val KEY_NAME = "user_name"
        private const val KEY_EMAIL = "user_email"
        private const val KEY_PHONE = "user_phone"
        private const val KEY_LOGGED_IN = "logged_in"
    }
}
