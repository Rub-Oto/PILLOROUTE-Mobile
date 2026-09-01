package com.example.pilloroute

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.pilloroute.model.IncidentReport
import com.example.pilloroute.screens.AlertsScreen
import com.example.pilloroute.screens.HomeScreen
import com.example.pilloroute.screens.IncidentScreen
import com.example.pilloroute.screens.LoginScreen
import com.example.pilloroute.screens.ProfileScreen
import com.example.pilloroute.screens.RegisterScreen
import com.example.pilloroute.screens.RouteScreen
import com.example.pilloroute.screens.SplashScreen

enum class AppScreen {
    SPLASH,
    LOGIN,
    REGISTER,
    HOME,
    ROUTE,
    ALERTS,
    PROFILE,
    INCIDENT
}

@Composable
fun App() {

    var currentScreen by remember {
        mutableStateOf(AppScreen.SPLASH)
    }

    var userId by remember {
        mutableStateOf<Int?>(null)
    }

    var userName by remember {
        mutableStateOf("")
    }

    var incidentReports by remember {
        mutableStateOf<List<IncidentReport>>(
            emptyList()
        )
    }

    MaterialTheme {

        when (currentScreen) {

            AppScreen.SPLASH -> {

                SplashScreen(
                    onFinished = {
                        currentScreen =
                            AppScreen.LOGIN
                    }
                )
            }

            AppScreen.LOGIN -> {

                LoginScreen(
                    onLoginSuccess = { nombre, id ->

                        userName = nombre
                        userId = id

                        currentScreen =
                            AppScreen.HOME
                    },
                    onRegister = {
                        currentScreen =
                            AppScreen.REGISTER
                    }
                )
            }

            AppScreen.REGISTER -> {

                RegisterScreen(
                    onBack = {
                        currentScreen =
                            AppScreen.LOGIN
                    }
                )
            }

            AppScreen.HOME -> {

                HomeScreen(
                    onNavigate = { screen ->
                        currentScreen = screen
                    }
                )
            }

            AppScreen.ROUTE -> {

                RouteScreen(
                    onNavigate = { screen ->
                        currentScreen = screen
                    }
                )
            }

            AppScreen.ALERTS -> {

                AlertsScreen(
                    reports = incidentReports,

                    onDeleteReport = { reportId ->
                        val updatedList = mutableListOf<IncidentReport>()
                        for (report in incidentReports) {
                            if (report.id != reportId) {
                                updatedList.add(report)
                            }
                        }
                        incidentReports = updatedList
                    },

                    onNavigate = { screen ->
                        currentScreen = screen
                    }
                )
            }

            AppScreen.PROFILE -> {

                ProfileScreen(
                    nombreUsuario = userName,

                    onNavigate = { screen ->
                        currentScreen = screen
                    },

                    onLogout = {
                        userId = null
                        userName = ""
                        incidentReports = emptyList()

                        currentScreen =
                            AppScreen.LOGIN
                    }
                )
            }

            AppScreen.INCIDENT -> {

                IncidentScreen(
                    onBack = {
                        currentScreen =
                            AppScreen.ROUTE
                    },

                    onIncidentSent = { report ->

                        var newId = 1

                        for (savedReport in incidentReports) {
                            if (savedReport.id >= newId) {
                                newId =
                                    savedReport.id + 1
                            }
                        }

                        val newReport =
                            report.copy(
                                id = newId,
                                userId = userId
                            )

                        val updatedList = mutableListOf<IncidentReport>()
                        for (savedReport in incidentReports) {
                            updatedList.add(savedReport)
                        }
                        updatedList.add(newReport)

                        incidentReports = updatedList

                        currentScreen =
                            AppScreen.ALERTS
                    }
                )
            }
        }
    }
}