package com.example.pilloroute.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.pilloroute.network.ApiService
import com.example.pilloroute.network.LoginUser
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

data class ProfileUiState(
    val isLoading: Boolean = false,
    val user: LoginUser? = null,
    val errorMessage: String = ""
)

class ProfileViewModel {

    private val apiService = ApiService()

    private val scope = MainScope()

    var uiState by mutableStateOf(ProfileUiState())
        private set

    fun cargarPerfil() {

        uiState = uiState.copy(
            isLoading = true,
            errorMessage = ""
        )

        scope.launch {

            try {

                val usuario = apiService.getUser()

                uiState = uiState.copy(
                    isLoading = false,
                    user = usuario,
                    errorMessage = ""
                )

            } catch (exception: Exception) {

                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = "No se pudo cargar el perfil"
                )
            }
        }
    }
}