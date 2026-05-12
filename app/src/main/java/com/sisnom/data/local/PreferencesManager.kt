package com.sisnom.data.local

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {

    private val preferences: SharedPreferences =
        context.getSharedPreferences("sisnom_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_TOKEN = "token"
        private const val KEY_ROLE = "role"
        private const val KEY_EMAIL = "email"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_NAME = "user_name"
    }

    fun saveToken(token: String) {
        preferences.edit().putString(KEY_TOKEN, token).apply()
    }

    fun getToken(): String? = preferences.getString(KEY_TOKEN, null)

    fun saveRole(role: String) {
        preferences.edit().putString(KEY_ROLE, role).apply()
    }

    fun getRole(): String? = preferences.getString(KEY_ROLE, null)

    fun saveEmail(email: String) {
        preferences.edit().putString(KEY_EMAIL, email).apply()
    }

    fun getEmail(): String? = preferences.getString(KEY_EMAIL, null)

    fun saveUserId(userId: Long) {
        preferences.edit().putLong(KEY_USER_ID, userId).apply()
    }

    fun getUserId(): Long = preferences.getLong(KEY_USER_ID, 0)

    fun saveUserName(name: String) {
        preferences.edit().putString(KEY_USER_NAME, name).apply()
    }

    fun getUserName(): String? = preferences.getString(KEY_USER_NAME, null)

    fun clearAllData() {
        preferences.edit().clear().apply()
    }

    fun isLoggedIn(): Boolean = !getToken().isNullOrEmpty()
}
