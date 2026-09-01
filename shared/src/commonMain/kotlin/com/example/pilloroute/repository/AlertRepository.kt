package com.example.pilloroute.repository

import com.example.pilloroute.model.Alert
import com.example.pilloroute.network.ApiService

class AlertRepository {

    private val apiService =
        ApiService()

    suspend fun getAlerts(): List<Alert> {

        return apiService.getAlerts()
    }
}