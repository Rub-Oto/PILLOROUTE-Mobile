package com.example.pilloroute.model

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class UserDto(
    val id: Int,
    val name: String,
    val email: String
)

@Serializable
data class AuthResponse(
    val status: String,
    val token: String? = null,
    val user: UserDto? = null,
    val message: String? = null
)