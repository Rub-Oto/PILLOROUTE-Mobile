package com.example.pilloroute.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RouteInfo(
    val id: Int = 0,
    @SerialName("latitud_origen")
    val latitudOrigen: Double,
    @SerialName("longitud_origen")
    val longitudOrigen: Double,
    @SerialName("latitud_destino")
    val latitudDestino: Double,
    @SerialName("longitud_destino")
    val longitudDestino: Double,
    val estado: String = ""
)