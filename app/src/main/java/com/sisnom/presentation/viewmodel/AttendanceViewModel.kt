package com.sisnom.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sisnom.data.api.Attendance
import com.sisnom.domain.repository.AttendanceRepository
import kotlinx.coroutines.launch

class AttendanceViewModel(private val attendanceRepository: AttendanceRepository) : ViewModel() {

    private val _myAttendance = MutableLiveData<List<Attendance>>()
    val myAttendance: LiveData<List<Attendance>> = _myAttendance

    private val _lastCheckInTime = MutableLiveData<String>()
    val lastCheckInTime: LiveData<String> = _lastCheckInTime

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun getMyAttendance() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = attendanceRepository.getMyAttendance()
            _isLoading.value = false

            result.onSuccess { list ->
                _myAttendance.value = list
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al cargar asistencia"
            }
        }
    }

    fun checkIn() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = attendanceRepository.checkIn()
            _isLoading.value = false

            result.onSuccess { attendance ->
                _lastCheckInTime.value = attendance.entrada
                getMyAttendance()
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al registrar entrada"
            }
        }
    }

    fun checkOut(attendanceId: Long) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = attendanceRepository.checkOut(attendanceId)
            _isLoading.value = false

            result.onSuccess {
                getMyAttendance()
            }.onFailure {
                _errorMessage.value = it.message ?: "Error al registrar salida"
            }
        }
    }
}
