package com.example.pilloroute.repository

import com.example.pilloroute.model.IncidentReport
import com.example.pilloroute.network.ApiResponse
import com.example.pilloroute.network.ApiService

class IncidentRepository {

    private val apiService =
        ApiService()

    suspend fun sendIncident(
        incident: IncidentReport
    ): ApiResponse {

        return apiService.sendIncident(
            incident
        )
    }
}