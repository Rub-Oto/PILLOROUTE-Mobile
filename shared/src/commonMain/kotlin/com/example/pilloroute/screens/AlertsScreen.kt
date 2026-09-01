package com.example.pilloroute.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pilloroute.AppScreen
import com.example.pilloroute.components.BottomBar
import com.example.pilloroute.model.IncidentReport
import com.example.pilloroute.network.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val AlertsNavyBlue = Color(0xFF183A5A)
private val AlertsBackground = Color(0xFFF2F5F8)

@Composable
fun AlertsScreen(
    reports: List<IncidentReport> = emptyList(),
    onDeleteReport: (Int) -> Unit = {},
    onNavigate: (AppScreen) -> Unit
) {
    var listaIncidentes by remember { mutableStateOf<List<IncidentReport>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    // Función para cargar incidentes desde Laravel
    fun cargarIncidentes() {
        isLoading = true
        errorMessage = null
        scope.launch {
            try {
                val apiService = ApiService()
                val alertasBackend = withContext(Dispatchers.IO) {
                    apiService.getAlerts()
                }

                // Mapear alertas del backend a IncidentReport
                listaIncidentes = alertasBackend.map { alerta ->
                    IncidentReport(
                        id = alerta.id ?: 0,
                        tipoIncidente = alerta.tipo ?: "Incidente",
                        descripcion = alerta.descripcion ?: "",
                        latitud = alerta.latitud ?: 20.0820,
                        longitud = alerta.longitud ?: -98.3620,
                        fechaReporte = alerta.fecha ?: ""
                    )
                }
                isLoading = false
            } catch (e: Exception) {
                if (reports.isNotEmpty()) {
                    listaIncidentes = reports
                    isLoading = false
                } else {
                    isLoading = false
                    errorMessage = "No se pudieron obtener las alertas: ${e.message ?: "Error de conexión"}"
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        cargarIncidentes()
    }

    Scaffold(
        containerColor = AlertsBackground,
        bottomBar = {
            BottomBar(
                selectedScreen = AppScreen.ALERTS,
                onNavigate = onNavigate
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(AlertsBackground)
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 20.dp,
                bottom = 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Alertas e incidentes",
                    color = AlertsNavyBlue,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Consulta los reportes registrados durante tu ruta",
                    color = Color.Gray,
                    fontSize = 15.sp
                )
            }

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = AlertsNavyBlue)
                    }
                }
            } else if (errorMessage != null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Aviso",
                                color = AlertsNavyBlue,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = errorMessage!!,
                                color = Color.Gray,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = { cargarIncidentes() },
                                colors = ButtonDefaults.buttonColors(containerColor = AlertsNavyBlue)
                            ) {
                                Text("Reintentar")
                            }
                        }
                    }
                }
            } else if (listaIncidentes.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(
                                text = "Sin incidentes",
                                color = AlertsNavyBlue,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "No hay incidentes registrados actualmente.",
                                color = Color.Gray,
                                fontSize = 15.sp
                            )
                        }
                    }
                }
            } else {
                items(
                    items = listaIncidentes,
                    key = { report -> report.id }
                ) { report ->
                    IncidentAlertCard(
                        report = report,
                        onDelete = {
                            scope.launch {
                                try {
                                    val apiService = ApiService()
                                    val respuesta = withContext(Dispatchers.IO) {
                                        apiService.deleteIncident(report.id)
                                    }
                                    if (respuesta.success) {
                                        listaIncidentes = listaIncidentes.filter { it.id != report.id }
                                        onDeleteReport(report.id)
                                    }
                                } catch (e: Exception) {
                                    // Eliminación local en caso de desconexión
                                    listaIncidentes = listaIncidentes.filter { it.id != report.id }
                                    onDeleteReport(report.id)
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun IncidentAlertCard(
    report: IncidentReport,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = report.tipoIncidente,
                color = AlertsNavyBlue,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            if (report.descripcion.isNotEmpty()) {
                Text(
                    text = report.descripcion,
                    color = Color.DarkGray,
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text(
                text = "Coordenadas: ${report.latitud}, ${report.longitud}",
                color = Color.Gray,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(5.dp))

            report.fechaReporte?.let { fecha ->
                if (fecha.isNotEmpty()) {
                    Text(
                        text = "Fecha: $fecha",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            } ?: Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onDelete,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB3261E))
            ) {
                Text(
                    text = "ELIMINAR REPORTE",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}