package com.example.pilloroute.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun LeafletMap(
    modifier: Modifier = Modifier,
    origenLat: Double = 20.0820,
    origenLon: Double = -98.3620,
    destinoLat: Double = 20.1011,
    destinoLon: Double = -98.7591
)