package com.example.pilloroute.network

import com.example.pilloroute.model.Alert
import com.example.pilloroute.model.IncidentReport
import com.example.pilloroute.model.RouteInfo
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class LoginUser(
    val id: Int = 0,
    val name: String = "",
    val email: String = "",
    val telefono: String? = null
)

@Serializable
data class LoginResponse(
    val success: Boolean = false,
    val message: String = "",
    val token: String? = null,
    val user: LoginUser? = null
)

@Serializable
data class RegisterRequest(
    val name: String,
    val email: String,
    val telefono: String,
    val password: String,
    val password_confirmation: String
)

@Serializable
data class RegisterResponse(
    val success: Boolean = false,
    val message: String = "",
    val token: String? = null,
    val user: LoginUser? = null
)

@Serializable
data class ApiResponse(
    val success: Boolean = false,
    val message: String = ""
)

@Serializable
data class GpsLocationRequest(
    val latitud: Double,
    val longitud: Double,
    val velocidad: Double? = null
)

class ApiService {

    private val client get() = ApiConfig.httpClient

    suspend fun login(
        email: String,
        password: String
    ): LoginResponse {

        val response: LoginResponse =
            client.post("${ApiConfig.BASE_URL}api/login") {
                contentType(ContentType.Application.Json)
                header("Accept", "application/json")
                setBody(
                    LoginRequest(
                        email = email,
                        password = password
                    )
                )
            }.body()

        val token = response.token
        val user = response.user

        if (response.success && token != null && user != null) {
            ApiConfig.saveSession(
                token = token,
                id = user.id,
                name = user.name,
                email = user.email
            )
        }

        return response
    }

    suspend fun register(
        nombre: String,
        correo: String,
        telefono: String,
        contrasena: String
    ): RegisterResponse {

        return client.post("${ApiConfig.BASE_URL}api/register") {
            contentType(ContentType.Application.Json)
            header("Accept", "application/json")
            setBody(
                RegisterRequest(
                    name = nombre,
                    email = correo,
                    telefono = telefono,
                    password = contrasena,
                    password_confirmation = contrasena
                )
            )
        }.body()
    }

    suspend fun getUser(): LoginUser {
        return client.get("${ApiConfig.BASE_URL}api/perfil") {
            header("Accept", "application/json")
        }.body()
    }

    suspend fun getRoute(): RouteInfo {
        return client.get("${ApiConfig.BASE_URL}api/mi-ruta") {
            header("Accept", "application/json")
        }.body()
    }

    suspend fun getAlerts(): List<Alert> {
        return client.get("${ApiConfig.BASE_URL}api/alertas") {
            header("Accept", "application/json")
        }.body()
    }

    suspend fun sendIncident(
        incident: IncidentReport
    ): ApiResponse {

        return client.post("${ApiConfig.BASE_URL}api/incidentes") {
            contentType(ContentType.Application.Json)
            header("Accept", "application/json")
            setBody(incident)
        }.body()
    }

    suspend fun deleteIncident(id: Int): ApiResponse {
        return client.delete("${ApiConfig.BASE_URL}api/incidentes/$id") {
            header("Accept", "application/json")
        }.body()
    }

    suspend fun enviarCoordenadasGps(
        latitud: Double,
        longitud: Double,
        velocidad: Double? = null
    ): ApiResponse {

        return client.post("${ApiConfig.BASE_URL}api/actualizar-gps") {
            contentType(ContentType.Application.Json)
            header("Accept", "application/json")
            setBody(
                GpsLocationRequest(
                    latitud = latitud,
                    longitud = longitud,
                    velocidad = velocidad
                )
            )
        }.body()
    }

    suspend fun logout(): ApiResponse {

        val response: ApiResponse =
            client.post("${ApiConfig.BASE_URL}api/logout") {
                header("Accept", "application/json")
            }.body()

        if (response.success) {
            ApiConfig.clearSession()
        }

        return response
    }
}