package com.example.pilloroute.model

import kotlinx.serialization.Serializable

@Serializable
data class Vehicle(
    val id: Int = 0,
    val unidad: String = "",
    val placas: String = "",
    val marca: String = "",
    val modelo: String = "",
    val estado: String = ""
)