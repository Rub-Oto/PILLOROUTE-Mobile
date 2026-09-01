package com.example.pilloroute.repository

import com.example.pilloroute.model.IncidentReport
import com.example.pilloroute.model.LoginRequest
import com.example.pilloroute.model.AuthResponse
import com.example.pilloroute.model.RouteInfo
import com.example.pilloroute.network.ApiClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class RouteRepository {

    // 1. Iniciar Sesión en Laravel
    suspend fun login(email: String, pass: String): AuthResponse {
        return try {
            val response: AuthResponse = ApiClient.httpClient.post("${ApiClient.BASE_URL}/login") {
                contentType(ContentType.Application.Json)
                setBody(LoginRequest(email = email, password = pass))
            }.body()

            // Almacenar el token devuelto
            if (response.token != null) {
                ApiClient.userToken = response.token
            }
            response
        } catch (e: Exception) {
            AuthResponse(status = "error", message = e.message ?: "Error al conectar con el servidor")
        }
    }

    // 2. Obtener Ruta Asignada desde la BD
    suspend fun getAssignedRoute(): RouteInfo {
        return ApiClient.httpClient.get("${ApiClient.BASE_URL}/ruta-asignada").body()
    }

    // 3. Enviar Incidente a la BD
    suspend fun sendIncident(report: IncidentReport): Boolean {
        return try {
            ApiClient.httpClient.post("${ApiClient.BASE_URL}/incidentes") {
                contentType(ContentType.Application.Json)
                setBody(report)
            }
            true
        } catch (e: Exception) {
            false
        }
    }
}