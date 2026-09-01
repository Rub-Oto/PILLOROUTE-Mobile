package com.example.pilloroute.repository

import com.example.pilloroute.network.ApiService
import com.example.pilloroute.network.LoginResponse
import com.example.pilloroute.network.RegisterResponse

class AuthRepository {

    private val apiService =
        ApiService()

    suspend fun login(
        correo: String,
        contrasena: String
    ): LoginResponse {

        return apiService.login(
            email = correo,
            password = contrasena
        )
    }

    suspend fun register(
        nombre: String,
        correo: String,
        telefono: String,
        contrasena: String
    ): RegisterResponse {

        return apiService.register(
            nombre = nombre,
            correo = correo,
            telefono = telefono,
            contrasena = contrasena
        )
    }
}