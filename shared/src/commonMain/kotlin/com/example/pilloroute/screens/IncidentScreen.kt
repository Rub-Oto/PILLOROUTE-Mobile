package com.example.pilloroute.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pilloroute.model.IncidentReport
import com.example.pilloroute.network.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val AzulPrimario = Color(0xFF133E87)
private val FondoPantalla = Color(0xFFF4F6F8)
private val BlancoCard = Color.White
private val TextoMuted = Color(0xFF6B7280)
private val BotonGris = Color(0xFF64748B)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncidentScreen(
    onBack: () -> Unit,
    onIncidentSent: (IncidentReport) -> Unit = {}
) {
    var tipoIncidente by remember { mutableStateOf("Falla mecánica") }
    var descripcion by remember { mutableStateOf("") }
    var latitud by remember { mutableStateOf("20.0820") }
    var longitud by remember { mutableStateOf("-98.3620") }

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Reportar Incidente",
                        color = AzulPrimario,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = FondoPantalla)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(FondoPantalla)
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = BlancoCard),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = tipoIncidente,
                            onValueChange = { tipoIncidente = it },
                            label = { Text("Tipo de incidente") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )

                        OutlinedTextField(
                            value = descripcion,
                            onValueChange = { descripcion = it },
                            label = { Text("Descripción") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 3,
                            shape = RoundedCornerShape(10.dp)
                        )

                        OutlinedTextField(
                            value = latitud,
                            onValueChange = { latitud = it },
                            label = { Text("Latitud GPS") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )

                        OutlinedTextField(
                            value = longitud,
                            onValueChange = { longitud = it },
                            label = { Text("Longitud GPS") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )

                        if (errorMessage != null) {
                            Text(
                                text = errorMessage!!,
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            // Botón Enviar
            item {
                Button(
                    onClick = {
                        if (descripcion.isNotBlank() && !isLoading) {
                            isLoading = true
                            errorMessage = null

                            val nuevoIncidente = IncidentReport(
                                tipoIncidente = tipoIncidente,
                                descripcion = descripcion,
                                latitud = latitud.toDoubleOrNull() ?: 20.0820,
                                longitud = longitud.toDoubleOrNull() ?: -98.3620
                            )

                            coroutineScope.launch {
                                try {
                                    val apiService = ApiService()
                                    val response = withContext(Dispatchers.IO) {
                                        apiService.sendIncident(nuevoIncidente)
                                    }
                                    isLoading = false
                                    if (response.success) {
                                        onIncidentSent(nuevoIncidente)
                                        onBack()
                                    } else {
                                        errorMessage = if (response.message.isNotBlank()) response.message else "Error al registrar incidente"
                                    }
                                } catch (e: Exception) {
                                    isLoading = false
                                    errorMessage = "Error de red: ${e.message ?: "Sin conexión"}"
                                }
                            }
                        }
                    },
                    enabled = !isLoading && descripcion.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = AzulPrimario),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                    } else {
                        Text(
                            text = "ENVIAR REPORTE",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            // Botón Cancelar / Volver
            item {
                OutlinedButton(
                    onClick = onBack,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = "CANCELAR",
                        color = BotonGris,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(10.dp)) }
        }
    }
}