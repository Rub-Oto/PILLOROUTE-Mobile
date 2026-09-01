package com.example.pilloroute.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.pilloroute.repository.AuthRepository
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

data class RegisterUiState(
    val nombre: String = "",
    val correo: String = "",
    val telefono: String = "",
    val contrasena: String = "",
    val confirmarContrasena: String = "",
    val isLoading: Boolean = false,
    val success: Boolean = false,
    val message: String = ""
)

class RegisterViewModel {

    private val repository =
        AuthRepository()

    private val scope = MainScope()

    var uiState by mutableStateOf(
        RegisterUiState()
    )
        private set

    fun onNombreChange(
        value: String
    ) {
        uiState = uiState.copy(
            nombre = value,
            message = "",
            success = false
        )
    }

    fun onCorreoChange(
        value: String
    ) {
        uiState = uiState.copy(
            correo = value,
            message = "",
            success = false
        )
    }

    fun onTelefonoChange(
        value: String
    ) {
        uiState = uiState.copy(
            telefono = value,
            message = "",
            success = false
        )
    }

    fun onContrasenaChange(
        value: String
    ) {
        uiState = uiState.copy(
            contrasena = value,
            message = "",
            success = false
        )
    }

    fun onConfirmarChange(
        value: String
    ) {
        uiState = uiState.copy(
            confirmarContrasena = value,
            message = "",
            success = false
        )
    }

    fun register() {

        if (uiState.nombre == "") {
            uiState = uiState.copy(
                message =
                    "Escribe tu nombre"
            )
            return
        }

        if (uiState.correo == "") {
            uiState = uiState.copy(
                message =
                    "Escribe tu correo"
            )
            return
        }

        var tieneArroba = false
        var index = 0
        val largoCorreo = uiState.correo.length
        while (index < largoCorreo) {
            if (uiState.correo[index] == '@') {
                tieneArroba = true
                break
            }
            index++
        }

        if (!tieneArroba) {
            uiState = uiState.copy(
                message =
                    "Escribe un correo válido"
            )
            return
        }

        if (uiState.telefono == "") {
            uiState = uiState.copy(
                message =
                    "Escribe tu teléfono"
            )
            return
        }

        if (uiState.contrasena == "") {
            uiState = uiState.copy(
                message =
                    "Escribe una contraseña"
            )
            return
        }

        if (uiState.contrasena.length < 6) {
            uiState = uiState.copy(
                message =
                    "La contraseña debe tener mínimo 6 caracteres"
            )
            return
        }

        if (
            uiState.contrasena !=
            uiState.confirmarContrasena
        ) {
            uiState = uiState.copy(
                message =
                    "Las contraseñas no coinciden"
            )
            return
        }

        uiState = uiState.copy(
            isLoading = true,
            success = false,
            message = ""
        )

        scope.launch {

            try {

                val response =
                    repository.register(
                        nombre =
                            uiState.nombre,
                        correo =
                            uiState.correo,
                        telefono =
                            uiState.telefono,
                        contrasena =
                            uiState.contrasena
                    )

                if (response.success) {

                    uiState = uiState.copy(
                        isLoading = false,
                        success = true,
                        message =
                            if (
                                response.message != ""
                            ) {
                                response.message
                            } else {
                                "Usuario registrado correctamente"
                            }
                    )

                } else {

                    uiState = uiState.copy(
                        isLoading = false,
                        success = false,
                        message =
                            if (
                                response.message != ""
                            ) {
                                response.message
                            } else {
                                "No se pudo registrar el usuario"
                            }
                    )
                }

            } catch (
                exception: Exception
            ) {

                uiState = uiState.copy(
                    isLoading = false,
                    success = false,
                    message =
                        "Error de conexión: " +
                                (
                                        exception.message
                                            ?: "No se pudo conectar con Laravel"
                                        )
                )
            }
        }
    }

    fun resetSuccess() {
        uiState = uiState.copy(
            success = false,
            message = ""
        )
    }
}