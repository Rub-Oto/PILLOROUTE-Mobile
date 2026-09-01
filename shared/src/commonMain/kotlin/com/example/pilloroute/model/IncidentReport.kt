package com.example.pilloroute.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class IncidentReport(
    val id: Int = 0,
    @SerialName(value = "user_id")
    val userId: Int? = null,
    @SerialName(value = "tipo") // <-- Cambiado de tipo_incidente a tipo
    val tipoIncidente: String,
    @SerialName(value = "descripcion") // <-- Asegurar que coincida
    val descripcion: String,
    val latitud: Double,
    val longitud: Double,
    @SerialName(value = "fecha_reporte")
    val fechaReporte: String? = null
)