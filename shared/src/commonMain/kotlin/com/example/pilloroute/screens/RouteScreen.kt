package com.example.pilloroute.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pilloroute.AppScreen
import com.example.pilloroute.components.LeafletMap

private val AzulPrimario = Color(0xFF133E87)
private val NaranjaBoton = Color(0xFFF59E0B)
private val FondoPantalla = Color(0xFFF4F6F8)
private val BlancoCard = Color.White
private val TextoMuted = Color(0xFF6B7280)
private val AlertaAmarilla = Color(0xFFFEF3C7)
private val TextoAlerta = Color(0xFF92400E)

@Composable
fun RouteScreen(
    onNavigate: (AppScreen) -> Unit
) {
    val uriHandler = LocalUriHandler.current

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = false,
                    onClick = { onNavigate(AppScreen.HOME) },
                    icon = { Text("🏠", fontSize = 18.sp) },
                    label = { Text("Inicio", color = TextoMuted) }
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Text("📍", fontSize = 18.sp) },
                    label = { Text("Ruta", fontWeight = FontWeight.Bold, color = AzulPrimario) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { onNavigate(AppScreen.ALERTS) },
                    icon = { Text("🔔", fontSize = 18.sp) },
                    label = { Text("Alertas", color = TextoMuted) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { onNavigate(AppScreen.PROFILE) },
                    icon = { Text("👤", fontSize = 18.sp) },
                    label = { Text("Perfil", color = TextoMuted) }
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(FondoPantalla)
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item { Spacer(modifier = Modifier.height(2.dp)) }

            // 1. Contenedor del Mapa Interactivo Leaflet + OSRM
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    LeafletMap(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(16.dp)),
                        origenLat = 20.0820,
                        origenLon = -98.3620,
                        destinoLat = 20.1011,
                        destinoLon = -98.7591
                    )
                }
            }

            // 2. ETA y Distancia Restante
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = BlancoCard),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("ETA", color = TextoMuted, fontSize = 11.sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("14:35 hrs", color = AzulPrimario, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = BlancoCard),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Distancia restante", color = TextoMuted, fontSize = 11.sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("128 km", color = AzulPrimario, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // 3. Restricción activa
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = AlertaAmarilla),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "⚠ Restricción activa",
                            color = TextoAlerta,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Puente con límite de altura 4.2 m",
                            color = Color(0xFF78350F),
                            fontSize = 12.sp
                        )
                        Text(
                            text = "A 12 km de tu posición",
                            color = TextoAlerta,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            // 4. Próxima parada técnica
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = BlancoCard),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "▣ Próxima parada técnica",
                            color = AzulPrimario,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Descanso obligatorio en 45 min",
                            color = TextoMuted,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // 5. Botones de acción inferiores
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onNavigate(AppScreen.INCIDENT) },
                        colors = ButtonDefaults.buttonColors(containerColor = AzulPrimario),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        contentPadding = PaddingValues(horizontal = 4.dp)
                    ) {
                        Text(
                            text = "Reportar incidente",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            textAlign = TextAlign.Center
                        )
                    }

                    Button(
                        onClick = {
                            try {
                                uriHandler.openUri("tel:7751234567")
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NaranjaBoton),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        contentPadding = PaddingValues(horizontal = 4.dp)
                    ) {
                        Text(
                            text = "Llamar a despacho",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(10.dp)) }
        }
    }
}