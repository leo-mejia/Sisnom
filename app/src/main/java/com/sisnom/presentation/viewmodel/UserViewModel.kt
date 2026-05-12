package com.sisnom.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sisnom.data.model.User
import com.sisnom.domain.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _profileData = MutableLiveData<User>()
    val profileData: LiveData<User> = _profileData

    private val _employees = MutableLiveData<List<User>>()
    val employees: LiveData<List<User>> = _employees

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun getProfile() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = userRepository.getProfile()
            _isLoading.value = false

            result.onSuccess { user ->
                _profileData.value = user
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al cargar perfil"
            }
        }
    }

    fun updateProfile(user: User) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = userRepository.updateProfile(user)
            _isLoading.value = false

            result.onSuccess {
                _profileData.value = it
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al actualizar perfil"
            }
        }
    }

    fun getEmployees() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = userRepository.getEmployees()
            _isLoading.value = false

            result.onSuccess { list ->
                _employees.value = list
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al cargar empleados"
            }
        }
    }

    fun updateEmployeeStatus(employeeId: Long, status: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = userRepository.updateEmployeeStatus(employeeId, status)
            _isLoading.value = false

            result.onSuccess {
                getEmployees()
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al actualizar estado"
            }
        }
    }
}
