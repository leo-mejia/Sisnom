package com.sisnom.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sisnom.data.api.Request
import com.sisnom.domain.repository.RequestRepository
import kotlinx.coroutines.launch

class RequestViewModel(private val requestRepository: RequestRepository) : ViewModel() {

    private val _myRequests = MutableLiveData<List<Request>>()
    val myRequests: LiveData<List<Request>> = _myRequests

    private val _pendingRequests = MutableLiveData<List<Request>>()
    val pendingRequests: LiveData<List<Request>> = _pendingRequests

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun getMyRequests() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = requestRepository.getMyRequests()
            _isLoading.value = false

            result.onSuccess { list ->
                _myRequests.value = list
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al cargar solicitudes"
            }
        }
    }

    fun getPendingRequests() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = requestRepository.getPendingRequests()
            _isLoading.value = false

            result.onSuccess { list ->
                _pendingRequests.value = list
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al cargar solicitudes pendientes"
            }
        }
    }

    fun createRequest(tipo: String, descripcion: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val request = Request(tipo = tipo, descripcion = descripcion)
            val result = requestRepository.createRequest(request)
            _isLoading.value = false

            result.onSuccess {
                getMyRequests()
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al crear solicitud"
            }
        }
    }

    fun updateRequestStatus(requestId: Long, status: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = requestRepository.updateRequestStatus(requestId, status)
            _isLoading.value = false

            result.onSuccess {
                getPendingRequests()
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al actualizar solicitud"
            }
        }
    }
}
