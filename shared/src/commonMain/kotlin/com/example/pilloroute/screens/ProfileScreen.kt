package com.example.pilloroute.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pilloroute.AppScreen
import com.example.pilloroute.data.SessionManager

private val AzulPrimario = Color(0xFF133E87)
private val FondoPantalla = Color(0xFFF4F6F8)
private val BlancoCard = Color.White
private val TextoMuted = Color(0xFF6B7280)
private val BotonRojo = Color(0xFFB91C1C)

@Composable
fun ProfileScreen(
    nombreUsuario: String = "",
    onNavigate: (AppScreen) -> Unit,
    onLogout: () -> Unit
) {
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
                    selected = true,
                    onClick = { },
                    icon = { Text("👤", fontSize = 18.sp) },
                    label = { Text("Perfil", fontWeight = FontWeight.Bold, color = AzulPrimario) }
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Spacer(modifier = Modifier.height(10.dp)) }

            // Título
            item {
                Text(
                    text = "Perfil del operador",
                    color = AzulPrimario,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Tarjeta de Datos
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = BlancoCard),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Column {
                            Text("Nombre", color = TextoMuted, fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            val nombreMostrado = when {
                                nombreUsuario.isNotBlank() -> nombreUsuario
                                SessionManager.userName.isNotBlank() && SessionManager.userName != "Operador" -> SessionManager.userName
                                else -> "Juan Pérez"
                            }
                            Text(
                                text = nombreMostrado,
                                color = AzulPrimario,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Column {
                            Text("Número de operador", color = TextoMuted, fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("OP-0015", color = AzulPrimario, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        }

                        Column {
                            Text("Unidad asignada", color = TextoMuted, fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("T3-S2", color = AzulPrimario, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        }

                        Column {
                            Text("Placa", color = TextoMuted, fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("45-AB-21", color = AzulPrimario, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(8.dp)) }

            // Botón Cerrar Sesión
            item {
                Button(
                    onClick = {
                        SessionManager.clear()
                        onLogout()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BotonRojo),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = "Cerrar sesión",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}