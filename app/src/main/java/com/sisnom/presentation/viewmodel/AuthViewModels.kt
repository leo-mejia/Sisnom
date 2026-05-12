package com.sisnom.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sisnom.domain.repository.AuthRepository
import com.sisnom.data.model.LoginResponse
import com.sisnom.data.model.RegisterRequest
import kotlinx.coroutines.launch

class LoginViewModel(private val authRepository: AuthRepository) : ViewModel() {

    private val _loginResult = MutableLiveData<Result<LoginResponse>>()
    val loginResult: LiveData<Result<LoginResponse>> = _loginResult

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = authRepository.login(email, password)
            _isLoading.value = false

            result.onSuccess {
                _loginResult.value = Result.success(it)
            }.onFailure {
                _errorMessage.value = it.message ?: "Error de conexión"
            }
        }
    }
}

class RegisterViewModel(private val authRepository: AuthRepository) : ViewModel() {

    private val _registerResult = MutableLiveData<Result<LoginResponse>>()
    val registerResult: LiveData<Result<LoginResponse>> = _registerResult

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun register(request: RegisterRequest) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = authRepository.register(request)
            _isLoading.value = false

            result.onSuccess {
                _registerResult.value = Result.success(it)
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al registrar"
            }
        }
    }
}
