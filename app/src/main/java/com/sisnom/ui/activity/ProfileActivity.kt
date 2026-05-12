package com.sisnom.ui.activity

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.sisnom.data.api.RetrofitClient
import com.sisnom.data.local.PreferencesManager
import com.sisnom.data.model.User
import com.sisnom.domain.repository.UserRepositoryImpl
import com.sisnom.presentation.viewmodel.UserViewModel
import com.sisnom.presentation.factory.UserViewModelFactory
import com.sisnom.R

class ProfileActivity : AppCompatActivity() {

    private lateinit var userViewModel: UserViewModel
    private lateinit var preferencesManager: PreferencesManager
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        preferencesManager = PreferencesManager(this)

        // Setup ViewModel
        val apiService = RetrofitClient.getApiService(this)
        val repository = UserRepositoryImpl(apiService)
        val factory = UserViewModelFactory(repository)
        userViewModel = ViewModelProvider(this, factory).get(UserViewModel::class.java)

        progressBar = findViewById(R.id.progress_bar)

        // Get views
        val nombresInput: EditText = findViewById(R.id.et_nombres)
        val apellidosInput: EditText = findViewById(R.id.et_apellidos)
        val emailInput: EditText = findViewById(R.id.et_email)
        val cargoInput: EditText = findViewById(R.id.et_cargo)
        val departamentoInput: EditText = findViewById(R.id.et_departamento)
        val updateButton: Button = findViewById(R.id.btn_update)
        val deactivateButton: Button = findViewById(R.id.btn_deactivate)
        val errorMessage: TextView = findViewById(R.id.tv_error)

        // Observe
        userViewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) ProgressBar.VISIBLE else ProgressBar.GONE
        }

        userViewModel.profileData.observe(this) { user ->
            nombresInput.setText(user.nombres)
            apellidosInput.setText(user.apellidos)
            emailInput.setText(user.email)
            cargoInput.setText(user.cargo)
            departamentoInput.setText(user.departamento)
        }

        userViewModel.errorMessage.observe(this) { error ->
            errorMessage.text = error
            errorMessage.visibility = TextView.VISIBLE
        }

        // Load profile
        userViewModel.getProfile()

        // Click listeners
        updateButton.setOnClickListener {
            val updatedUser = User(
                nombres = nombresInput.text.toString(),
                apellidos = apellidosInput.text.toString(),
                email = emailInput.text.toString(),
                cargo = cargoInput.text.toString(),
                departamento = departamentoInput.text.toString()
            )
            userViewModel.updateProfile(updatedUser)
        }

        deactivateButton.setOnClickListener {
            userViewModel.let {
                // Handle deactivation
                preferencesManager.clearAllData()
                finish()
            }
        }
    }
}
