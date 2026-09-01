package com.example.pilloroute.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pilloroute.AppScreen

private val AzulPrimario = Color(0xFF133E87)
private val NaranjaBoton = Color(0xFFF59E0B)
private val FondoPantalla = Color(0xFFF4F6F8)
private val BlancoCard = Color.White
private val TextoMuted = Color(0xFF6B7280)
private val AlertaAmarilla = Color(0xFFFEF3C7)
private val TextoAlerta = Color(0xFF92400E)

@Composable
fun HomeScreen(
    onNavigate: (AppScreen) -> Unit
) {
    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Text("🏠", fontSize = 18.sp) },
                    label = { Text("Inicio", fontWeight = FontWeight.Bold, color = AzulPrimario) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { onNavigate(AppScreen.ROUTE) },
                    icon = { Text("📍", fontSize = 18.sp) },
                    label = { Text("Ruta", color = TextoMuted) }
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
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item { Spacer(modifier = Modifier.height(10.dp)) }

            // Título Principal
            item {
                Column {
                    Text(
                        text = "PILLOROUTE",
                        color = AzulPrimario,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Bienvenido, operador",
                        color = TextoMuted,
                        fontSize = 14.sp
                    )
                }
            }

            // Tarjeta Azul de Ruta Asignada
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = AzulPrimario),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Ruta asignada",
                            color = Color(0xFF93C5FD),
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "CDMX ➔ Querétaro",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Unidad T3-S2 • Placa 45-AB-21",
                            color = Color(0xFFE0E7FF),
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { onNavigate(AppScreen.ROUTE) },
                            colors = ButtonDefaults.buttonColors(containerColor = NaranjaBoton),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().height(46.dp)
                        ) {
                            Text(
                                text = "VER RUTA",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            // Subtítulo Resumen
            item {
                Text(
                    text = "Resumen del viaje",
                    color = AzulPrimario,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Cajas de ETA y Distancia
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = BlancoCard),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("ETA", color = TextoMuted, fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("14:35", color = AzulPrimario, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = BlancoCard),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Distancia", color = TextoMuted, fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("128 km", color = AzulPrimario, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Tarjeta Alerta Restricción
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = AlertaAmarilla),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "⚠ Restricción activa",
                            color = TextoAlerta,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Puente con altura máxima de 4.2 m",
                            color = Color(0xFF78350F),
                            fontSize = 13.sp
                        )
                        Text(
                            text = "Se encuentra a 12 km",
                            color = TextoAlerta,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // Tarjeta Parada Técnica
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = BlancoCard),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "📍 Próxima parada técnica",
                            color = AzulPrimario,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Descanso obligatorio en 45 minutos",
                            color = TextoMuted,
                            fontSize = 13.sp
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}