package com.example.pilloroute.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object ApiConfig {

    // 🟢 URL Base limpia de ngrok (terminada en /)
    const val BASE_URL = "https://slobbery-uncapped-stiffly.ngrok-free.dev/"

    var authToken: String? = null
        private set

    var currentUserId: Int = 0
    var currentUserName: String = ""
    var currentUserEmail: String = ""

    private var _httpClient: HttpClient? = null

    val httpClient: HttpClient
        get() {
            if (_httpClient == null) {
                _httpClient = buildClient()
            }
            return _httpClient!!
        }

    fun saveSession(token: String, id: Int, name: String, email: String) {
        authToken = token
        currentUserId = id
        currentUserName = name
        currentUserEmail = email
        // Reiniciar cliente para que tome el token activo de inmediato
        _httpClient = buildClient()
    }

    fun clearSession() {
        authToken = null
        currentUserId = 0
        currentUserName = ""
        currentUserEmail = ""
        _httpClient = buildClient()
    }

    fun createHttpClient(): HttpClient {
        return httpClient
    }

    private fun buildClient(): HttpClient {
        return HttpClient {
            defaultRequest {
                header("ngrok-skip-browser-warning", "true")
                header("Accept", "application/json")
                // Inyectar Authorization si hay token activo
                authToken?.let { token ->
                    header("Authorization", "Bearer $token")
                }
            }

            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        prettyPrint = true
                    }
                )
            }

            install(Logging) {
                logger = Logger.DEFAULT
                level = LogLevel.BODY
            }

            install(Auth) {
                bearer {
                    loadTokens {
                        authToken?.let { token ->
                            BearerTokens(accessToken = token, refreshToken = token)
                        }
                    }
                    sendWithoutRequest { true }
                }
            }
        }
    }
}