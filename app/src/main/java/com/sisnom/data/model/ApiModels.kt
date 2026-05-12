package com.sisnom.data.model

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    @SerializedName("mensaje")
    val message: String,
    val token: String?,
    val rol: String?,
    @SerializedName("correo")
    val email: String?
) {
    val success: Boolean get() = !token.isNullOrBlank()
}

data class RegisterRequest(
    val nombres: String,
    val apellidos: String,
    val email: String,
    val password: String,
    val rol: String,
    val tipoDoc: String,
    val numeroDoc: String,
    val cargo: String,
    val departamento: String,
    val telefono: String = "",
    val direccion: String = "",
    val fechaInicio: String = ""
)

data class User(
    @SerializedName("idEmpleado")
    val id: Long = 0,
    val nombres: String = "",
    val apellidos: String = "",
    @SerializedName("correo")
    val email: String = "",
    val rol: String = "",
    val cargo: String = "",
    val departamento: String = "",
    val telefono: String = "",
    val direccion: String = "",
    val estado: String = "activo"
)
