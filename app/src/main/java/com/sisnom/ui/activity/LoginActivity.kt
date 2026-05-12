package com.sisnom.ui.activity

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.sisnom.data.api.RetrofitClient
import com.sisnom.data.local.PreferencesManager
import com.sisnom.domain.repository.AuthRepositoryImpl
import com.sisnom.presentation.viewmodel.LoginViewModel
import com.sisnom.presentation.factory.AuthViewModelFactory
import com.sisnom.R

class LoginActivity : AppCompatActivity() {

    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var errorMessage: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var registerLink: Button // Cambiado de TextView a Button
    private lateinit var loginViewModel: LoginViewModel
    private lateinit var preferencesManager: PreferencesManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Initialize views
        emailInput = findViewById(R.id.et_email)
        passwordInput = findViewById(R.id.et_password)
        loginButton = findViewById(R.id.btn_login)
        errorMessage = findViewById(R.id.tv_error)
        progressBar = findViewById(R.id.progress_bar)
        registerLink = findViewById(R.id.tv_register_link)

        preferencesManager = PreferencesManager(this)

        // Setup ViewModel
        val apiService = RetrofitClient.getApiService(this)
        val repository = AuthRepositoryImpl(apiService)
        val factory = AuthViewModelFactory(repository)
        loginViewModel = ViewModelProvider(this, factory).get(LoginViewModel::class.java)

        // Observe
        loginViewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) ProgressBar.VISIBLE else ProgressBar.GONE
            loginButton.isEnabled = !isLoading
            loginButton.text = if (isLoading) "Cargando..." else "Iniciar Sesión"
        }

        loginViewModel.errorMessage.observe(this) { error ->
            errorMessage.visibility = if (error.isNotEmpty()) TextView.VISIBLE else TextView.GONE
            errorMessage.text = error
        }

        loginViewModel.loginResult.observe(this) { result ->
            result.onSuccess { response ->
                if (response.success && response.token != null) {
                    preferencesManager.saveToken(response.token)
                    preferencesManager.saveRole(response.rol ?: "empleado")
                    preferencesManager.saveEmail(response.email ?: "")

                    val intent = Intent(this, DashboardActivity::class.java).apply {
                        putExtra("role", response.rol)
                    }
                    startActivity(intent)
                    finish()
                } else {
                    errorMessage.text = response.message
                    errorMessage.visibility = TextView.VISIBLE
                }
            }
            result.onFailure { error ->
                errorMessage.text = "Error: ${error.message}"
                errorMessage.visibility = TextView.VISIBLE
            }
        }

        // Click listeners
        loginButton.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                errorMessage.text = "Por favor complete todos los campos"
                errorMessage.visibility = TextView.VISIBLE
            } else {
                errorMessage.visibility = TextView.GONE
                loginViewModel.login(email, password)
            }
        }

        registerLink.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        findViewById<TextView>(R.id.tv_forgot_password).setOnClickListener {
            Toast.makeText(this, "Funcionalidad no disponible", Toast.LENGTH_SHORT).show()
        }
    }
}
