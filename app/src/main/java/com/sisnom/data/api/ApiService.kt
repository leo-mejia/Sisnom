package com.sisnom.data.api

import com.sisnom.data.model.LoginRequest
import com.sisnom.data.model.LoginResponse
import com.sisnom.data.model.RegisterRequest
import com.sisnom.data.model.User
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Authentication endpoints
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("auth/registro")
    suspend fun register(@Body request: RegisterRequest): Response<LoginResponse>

    // Profile endpoints
    @GET("perfil")
    suspend fun getProfile(): Response<User>

    @POST("perfil")
    suspend fun updateProfile(@Body user: User): Response<User>

    @DELETE("perfil")
    suspend fun deactivateAccount(): Response<Unit>

    // Employees endpoints
    @GET("empleados")
    suspend fun getEmployees(): Response<List<User>>

    @PUT("empleados/{id}/estado")
    suspend fun updateEmployeeStatus(
        @Path("id") employeeId: Long,
        @Query("estado") estado: String
    ): Response<User>

    // Requests endpoints
    @GET("solicitudes/mis-solicitudes")
    suspend fun getMyRequests(): Response<List<Request>>

    @POST("solicitudes")
    suspend fun createRequest(@Body request: Request): Response<Request>

    @GET("solicitudes/pendientes")
    suspend fun getPendingRequests(): Response<List<Request>>

    @PUT("solicitudes/{id}/estado")
    suspend fun updateRequestStatus(
        @Path("id") requestId: Long,
        @Query("estado") estado: String
    ): Response<Request>

    // Attendance endpoints
    @POST("asistencia/entrada")
    suspend fun checkIn(): Response<Attendance>

    @POST("asistencia/salida/{id}")
    suspend fun checkOut(@Path("id") attendanceId: Long): Response<Attendance>

    @GET("asistencia/mi-asistencia")
    suspend fun getMyAttendance(): Response<List<Attendance>>
}

data class Request(
    val id: Long = 0,
    val tipo: String = "",
    val estado: String = "",
    val descripcion: String = "",
    val fecha: String = "",
    val fechaInicio: String? = null,
    val fechaFin: String? = null,
    val motivo: String? = null,
    val fechaCreada: String? = null
)

data class Attendance(
    val id: Long = 0,
    val entrada: String = "",
    val salida: String? = null,
    val fecha: String = "",
    val estado: String? = "Presente"
)
