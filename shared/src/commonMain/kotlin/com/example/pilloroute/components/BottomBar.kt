package com.example.pilloroute.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.pilloroute.AppScreen

private val NavyBlue = Color(0xFF183A5A)
private val LightBlue = Color(0xFFDCE8F2)

@Composable
fun BottomBar(
    selectedScreen: AppScreen,
    onNavigate: (AppScreen) -> Unit
) {

    NavigationBar(
        modifier = Modifier.fillMaxWidth(),
        containerColor = Color.White
    ) {

        NavigationBarItem(
            selected = selectedScreen == AppScreen.HOME,
            onClick = {
                onNavigate(AppScreen.HOME)
            },
            icon = {
                Text(
                    text = "⌂",
                    fontSize = 22.sp
                )
            },
            label = {
                Text(
                    text = "Inicio",
                    fontSize = 11.sp,
                    fontWeight = if (
                        selectedScreen == AppScreen.HOME
                    ) {
                        FontWeight.Bold
                    } else {
                        FontWeight.Normal
                    }
                )
            },
            colors = bottomBarColors()
        )

        NavigationBarItem(
            selected = selectedScreen == AppScreen.ROUTE,
            onClick = {
                onNavigate(AppScreen.ROUTE)
            },
            icon = {
                Text(
                    text = "◆",
                    fontSize = 19.sp
                )
            },
            label = {
                Text(
                    text = "Ruta",
                    fontSize = 11.sp,
                    fontWeight = if (
                        selectedScreen == AppScreen.ROUTE
                    ) {
                        FontWeight.Bold
                    } else {
                        FontWeight.Normal
                    }
                )
            },
            colors = bottomBarColors()
        )

        NavigationBarItem(
            selected = selectedScreen == AppScreen.ALERTS,
            onClick = {
                onNavigate(AppScreen.ALERTS)
            },
            icon = {
                Text(
                    text = "!",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            label = {
                Text(
                    text = "Alertas",
                    fontSize = 11.sp,
                    fontWeight = if (
                        selectedScreen == AppScreen.ALERTS
                    ) {
                        FontWeight.Bold
                    } else {
                        FontWeight.Normal
                    }
                )
            },
            colors = bottomBarColors()
        )

        NavigationBarItem(
            selected = selectedScreen == AppScreen.PROFILE,
            onClick = {
                onNavigate(AppScreen.PROFILE)
            },
            icon = {
                Text(
                    text = "●",
                    fontSize = 19.sp
                )
            },
            label = {
                Text(
                    text = "Perfil",
                    fontSize = 11.sp,
                    fontWeight = if (
                        selectedScreen == AppScreen.PROFILE
                    ) {
                        FontWeight.Bold
                    } else {
                        FontWeight.Normal
                    }
                )
            },
            colors = bottomBarColors()
        )
    }
}

@Composable
private fun bottomBarColors() =
    NavigationBarItemDefaults.colors(
        selectedIconColor = NavyBlue,
        selectedTextColor = NavyBlue,
        indicatorColor = LightBlue,
        unselectedIconColor = Color.Gray,
        unselectedTextColor = Color.Gray
    )