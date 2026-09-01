package com.example.pilloroute.model

import kotlinx.serialization.Serializable

@Serializable
data class OsrmResponse(
    val code: String = "",
    val routes: List<OsrmRoute>
)

@Serializable
data class OsrmRoute(
    val distance: Double = 0.0,
    val duration: Double = 0.0,
    val geometry: OsrmGeometry
)

@Serializable
data class OsrmGeometry(
    val type: String = "",
    val coordinates: List<List<Double>>
)

data class RoutePoint(
    val latitude: Double,
    val longitude: Double
)