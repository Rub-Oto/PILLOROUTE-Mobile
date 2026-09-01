package com.example.pilloroute.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.pilloroute.data.SessionManager
import com.example.pilloroute.repository.AuthRepository
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

data class LoginUiState(
    val correo: String = "",
    val contrasena: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String = "",
    val loginSuccess: Boolean = false,
    val userId: Int = 0,
    val nombre: String = ""
)

class LoginViewModel {

    private val repository = AuthRepository()
    private val scope = MainScope()

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onCorreoChange(value: String) {
        uiState = uiState.copy(
            correo = value,
            errorMessage = ""
        )
    }

    fun onContrasenaChange(value: String) {
        uiState = uiState.copy(
            contrasena = value,
            errorMessage = ""
        )
    }

    fun login() {
        if (uiState.correo.isEmpty()) {
            uiState = uiState.copy(errorMessage = "Escribe tu correo")
            return
        }

        if (uiState.contrasena.isEmpty()) {
            uiState = uiState.copy(errorMessage = "Escribe tu contraseña")
            return
        }

        uiState = uiState.copy(
            isLoading = true,
            errorMessage = "",
            loginSuccess = false
        )

        scope.launch {
            try {
                val response = repository.login(
                    correo = uiState.correo,
                    contrasena = uiState.contrasena
                )

                val user = response.user

                if (response.success && response.token != null && user != null) {
                    // Guardar datos y token de Sanctum en SessionManager
                    SessionManager.token = response.token
                    SessionManager.userName = user.name
                    SessionManager.userEmail = uiState.correo

                    uiState = uiState.copy(
                        isLoading = false,
                        loginSuccess = true,
                        userId = user.id,
                        nombre = user.name,
                        errorMessage = ""
                    )
                } else {
                    val mensaje = if (response.message.isNotEmpty()) {
                        response.message
                    } else {
                        "Correo o contraseña incorrectos"
                    }

                    uiState = uiState.copy(
                        isLoading = false,
                        loginSuccess = false,
                        errorMessage = mensaje
                    )
                }
            } catch (exception: Exception) {
                val detalle = exception.message
                val mensaje = if (detalle != null) {
                    "Error de conexión: $detalle"
                } else {
                    "No se pudo conectar con Laravel"
                }

                uiState = uiState.copy(
                    isLoading = false,
                    loginSuccess = false,
                    errorMessage = mensaje
                )
            }
        }
    }

    fun resetLoginSuccess() {
        uiState = uiState.copy(loginSuccess = false)
    }
}