package com.example.pilloroute.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.pilloroute.model.IncidentReport
import com.example.pilloroute.repository.IncidentRepository
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

data class IncidentUiState(
    val isLoading: Boolean = false,
    val success: Boolean = false,
    val message: String = ""
)

class IncidentViewModel {

    private val repository = IncidentRepository()

    private val scope = MainScope()

    var uiState by mutableStateOf(IncidentUiState())
        private set

    fun enviar(incident: IncidentReport) {

        uiState = IncidentUiState(isLoading = true)

        scope.launch {
            try {
                val response = repository.sendIncident(incident)

                uiState = IncidentUiState(
                    isLoading = false,
                    success = response.success,
                    message = response.message
                )

            } catch (e: Exception) {

                uiState = IncidentUiState(
                    isLoading = false,
                    success = false,
                    message = "No se pudo enviar el incidente"
                )
            }
        }
    }

    fun onCleared() {
        scope.cancel()
    }
}