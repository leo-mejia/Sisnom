package com.sisnom.domain.repository

import com.sisnom.data.api.ApiService
import com.sisnom.data.api.Attendance
import com.sisnom.data.api.Request
import com.sisnom.data.model.LoginRequest
import com.sisnom.data.model.User
import com.sisnom.data.model.LoginResponse
import com.sisnom.data.model.RegisterRequest

// Auth Repository Implementation
class AuthRepositoryImpl(private val apiService: ApiService) : AuthRepository {
    override suspend fun login(email: String, password: String): Result<LoginResponse> = try {
        val response = apiService.login(LoginRequest(email, password))
        if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun register(userData: RegisterRequest): Result<LoginResponse> = try {
        val response = apiService.register(userData)
        if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}

// User Repository Implementation
class UserRepositoryImpl(private val apiService: ApiService) : UserRepository {
    override suspend fun getProfile(): Result<User> = try {
        val response = apiService.getProfile()
        if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun updateProfile(user: User): Result<User> = try {
        val response = apiService.updateProfile(user)
        if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun deactivateAccount(): Result<Unit> = try {
        val response = apiService.deactivateAccount()
        if (response.isSuccessful) {
            Result.success(Unit)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun getEmployees(): Result<List<User>> = try {
        val response = apiService.getEmployees()
        if (response.isSuccessful) {
            Result.success(response.body() ?: emptyList())
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun updateEmployeeStatus(employeeId: Long, status: String): Result<User> = try {
        val response = apiService.updateEmployeeStatus(employeeId, status)
        if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}

// Request Repository Implementation
class RequestRepositoryImpl(private val apiService: ApiService) : RequestRepository {
    override suspend fun getMyRequests(): Result<List<Request>> = try {
        val response = apiService.getMyRequests()
        if (response.isSuccessful) {
            Result.success(response.body() ?: emptyList())
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun createRequest(request: Request): Result<Request> = try {
        val response = apiService.createRequest(request)
        if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun getPendingRequests(): Result<List<Request>> = try {
        val response = apiService.getPendingRequests()
        if (response.isSuccessful) {
            Result.success(response.body() ?: emptyList())
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun updateRequestStatus(requestId: Long, status: String): Result<Request> = try {
        val response = apiService.updateRequestStatus(requestId, status)
        if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}

// Attendance Repository Implementation
class AttendanceRepositoryImpl(private val apiService: ApiService) : AttendanceRepository {
    override suspend fun checkIn(): Result<Attendance> = try {
        val response = apiService.checkIn()
        if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun checkOut(attendanceId: Long): Result<Attendance> = try {
        val response = apiService.checkOut(attendanceId)
        if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun getMyAttendance(): Result<List<Attendance>> = try {
        val response = apiService.getMyAttendance()
        if (response.isSuccessful) {
            Result.success(response.body() ?: emptyList())
        } else {
            Result.failure(Exception(response.message()))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}
