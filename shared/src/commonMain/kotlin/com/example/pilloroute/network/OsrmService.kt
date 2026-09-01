package com.example.pilloroute.network

import com.example.pilloroute.model.OsrmResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object OsrmService {

    private const val BASE_URL =
        "https://router.project-osrm.org"

    private val client = HttpClient {

        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                }
            )
        }
    }

    suspend fun obtenerRuta(
        origenLatitud: Double,
        origenLongitud: Double,
        destinoLatitud: Double,
        destinoLongitud: Double
    ): OsrmResponse {

        val url =
            "$BASE_URL/route/v1/driving/" +
                    "$origenLongitud,$origenLatitud;" +
                    "$destinoLongitud,$destinoLatitud" +
                    "?overview=full&geometries=geojson"

        return client.get(url).body()
    }
}