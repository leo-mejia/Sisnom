package com.sisnom.ui.activity

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.sisnom.R
import com.sisnom.data.api.RetrofitClient
import com.sisnom.data.local.PreferencesManager
import com.sisnom.data.model.RegisterRequest
import com.sisnom.domain.repository.AuthRepositoryImpl
import com.sisnom.presentation.factory.AuthViewModelFactory
import com.sisnom.presentation.viewmodel.RegisterViewModel
import java.util.*

class RegisterActivity : AppCompatActivity() {

    private lateinit var registerViewModel: RegisterViewModel
    private lateinit var preferencesManager: PreferencesManager
    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        preferencesManager = PreferencesManager(this)

        // Setup ViewModel
        val apiService = RetrofitClient.getApiService(this)
        val repository = AuthRepositoryImpl(apiService)
        val factory = AuthViewModelFactory(repository)
        registerViewModel = ViewModelProvider(this, factory).get(RegisterViewModel::class.java)

        // Get views
        val btnBack: ImageButton = findViewById(R.id.btn_back)
        val rolSpinner: Spinner = findViewById(R.id.spinner_rol)
        val passwordInput: EditText = findViewById(R.id.et_password)
        val confirmPasswordInput: EditText = findViewById(R.id.et_confirm_password)
        
        val nombresInput: EditText = findViewById(R.id.et_nombres)
        val apellidosInput: EditText = findViewById(R.id.et_apellidos)
        val tipoDocSpinner: Spinner = findViewById(R.id.spinner_tipo_doc)
        val numeroDocInput: EditText = findViewById(R.id.et_numero_doc)
        
        val emailInput: EditText = findViewById(R.id.et_email)
        val telefonoInput: EditText = findViewById(R.id.et_telefono)
        val direccionInput: EditText = findViewById(R.id.et_direccion)
        
        val cargoInput: EditText = findViewById(R.id.et_cargo)
        val departamentoInput: EditText = findViewById(R.id.et_departamento)
        val fechaInicioInput: EditText = findViewById(R.id.et_fecha_inicio)
        
        val registerButton: Button = findViewById(R.id.btn_register)
        val discardButton: Button = findViewById(R.id.btn_discard) // Corregido ID
        val errorMessage: TextView = findViewById(R.id.tv_error)
        val progressBar: ProgressBar = findViewById(R.id.progress_bar)

        // Setup date picker
        fechaInicioInput.setOnClickListener {
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    val selectedDate = String.format(Locale.getDefault(), "%02d/%02d/%04d", day, month + 1, year)
                    fechaInicioInput.setText(selectedDate)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // Setup spinners
        ArrayAdapter.createFromResource(
            this,
            R.array.rol_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            rolSpinner.adapter = adapter
        }

        ArrayAdapter.createFromResource(
            this,
            R.array.tipo_doc_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            tipoDocSpinner.adapter = adapter
        }

        // Logic
        registerButton.setOnClickListener {
            val password = passwordInput.text.toString()
            val confirm = confirmPasswordInput.text.toString()

            if (password != confirm) {
                errorMessage.text = "Las contraseñas no coinciden"
                errorMessage.visibility = TextView.VISIBLE
                return@setOnClickListener
            }

            val request = RegisterRequest(
                nombres = nombresInput.text.toString(),
                apellidos = apellidosInput.text.toString(),
                email = emailInput.text.toString(),
                password = password,
                rol = rolSpinner.selectedItem.toString(),
                tipoDoc = tipoDocSpinner.selectedItem.toString(),
                numeroDoc = numeroDocInput.text.toString(),
                telefono = telefonoInput.text.toString(),
                direccion = direccionInput.text.toString(),
                cargo = cargoInput.text.toString(),
                departamento = departamentoInput.text.toString(),
                fechaInicio = fechaInicioInput.text.toString()
            )
            registerViewModel.register(request)
        }

        registerViewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) ProgressBar.VISIBLE else ProgressBar.GONE
            registerButton.isEnabled = !isLoading
        }

        btnBack.setOnClickListener { finish() }
        discardButton.setOnClickListener { finish() }
    }
}
