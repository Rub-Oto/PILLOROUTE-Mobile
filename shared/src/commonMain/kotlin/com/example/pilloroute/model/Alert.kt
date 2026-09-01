package com.example.pilloroute.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Alert(
    val id: Int = 0,
    val titulo: String = "",
    val mensaje: String = "",
    @SerialName("tipo_incidente")
    val tipo: String = "Incidente",
    @SerialName("descripcion_evento")
    val descripcion: String = "",
    val latitud: Double = 20.0820,
    val longitud: Double = -98.3620,
    @SerialName("created_at")
    val fecha: String = "",
    val leida: Boolean = false
)