package com.sisnom.ui.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sisnom.data.local.PreferencesManager

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val preferencesManager = PreferencesManager(this)
        val isLoggedIn = preferencesManager.isLoggedIn()

        if (isLoggedIn) {
            val role = preferencesManager.getRole()
            val intent = Intent(this, DashboardActivity::class.java).apply {
                putExtra("role", role)
            }
            startActivity(intent)
        } else {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        finish()
    }
}
