package com.sisnom.domain.repository

import com.sisnom.data.api.ApiService
import com.sisnom.data.api.Attendance
import com.sisnom.data.api.Request
import com.sisnom.data.model.LoginRequest
import com.sisnom.data.model.User
import com.sisnom.data.model.LoginResponse
import com.sisnom.data.model.RegisterRequest

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<LoginResponse>
    suspend fun register(userData: RegisterRequest): Result<LoginResponse>
}

interface UserRepository {
    suspend fun getProfile(): Result<User>
    suspend fun updateProfile(user: User): Result<User>
    suspend fun deactivateAccount(): Result<Unit>
    suspend fun getEmployees(): Result<List<User>>
    suspend fun updateEmployeeStatus(employeeId: Long, status: String): Result<User>
}

interface RequestRepository {
    suspend fun getMyRequests(): Result<List<Request>>
    suspend fun createRequest(request: Request): Result<Request>
    suspend fun getPendingRequests(): Result<List<Request>>
    suspend fun updateRequestStatus(requestId: Long, status: String): Result<Request>
}

interface AttendanceRepository {
    suspend fun checkIn(): Result<Attendance>
    suspend fun checkOut(attendanceId: Long): Result<Attendance>
    suspend fun getMyAttendance(): Result<List<Attendance>>
}
