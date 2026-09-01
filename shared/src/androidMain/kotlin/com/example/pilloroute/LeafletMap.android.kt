package com.example.pilloroute.components

import android.annotation.SuppressLint
import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@SuppressLint("SetJavaScriptEnabled")
@Composable
actual fun LeafletMap(
    modifier: Modifier,
    origenLat: Double,
    origenLon: Double,
    destinoLat: Double,
    destinoLon: Double
) {
    val htmlContent = """
        <!DOCTYPE html>
        <html>
        <head>
            <meta charset="utf-8" />
            <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
            <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css" />
            <script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
            <style>
                html, body { margin: 0; padding: 0; width: 100%; height: 100%; overflow: hidden; background-color: #E2E8F0; }
                #map { width: 100%; height: 100%; }
            </style>
        </head>
        <body>
            <div id="map"></div>
            <script>
                var map = L.map('map', { zoomControl: false }).setView([$origenLat, $origenLon], 11);
                
                // Usar servidor de capas públicas de alta disponibilidad (CartoDB OSM sin bloqueo)
                L.tileLayer('https://{s}.basemaps.cartocdn.com/rastertiles/voyager/{z}/{x}/{y}{r}.png', {
                    maxZoom: 19,
                    subdomains: 'abcd'
                }).addTo(map);

                var markerOrigen = L.marker([$origenLat, $origenLon]).addTo(map).bindPopup('Origen');
                var markerDestino = L.marker([$destinoLat, $destinoLon]).addTo(map).bindPopup('Destino');

                // Asegurar reajuste de tamaño del contenedor
                setTimeout(function() {
                    map.invalidateSize();
                }, 250);

                // Trazado con OSRM
                var url = 'https://router.project-osrm.org/route/v1/driving/$origenLon,$origenLat;$destinoLon,$destinoLat?overview=full&geometries=geojson';
                
                fetch(url)
                    .then(function(res) { return res.json(); })
                    .then(function(data) {
                        if (data.routes && data.routes.length > 0) {
                            var coords = data.routes[0].geometry.coordinates.map(function(c) { return [c[1], c[0]]; });
                            var poly = L.polyline(coords, { color: '#133E87', weight: 5 }).addTo(map);
                            map.fitBounds(poly.getBounds(), { padding: [25, 25] });
                        }
                    })
                    .catch(function(e) {
                        var fallbackPoly = L.polyline([[$origenLat, $origenLon], [$destinoLat, $destinoLon]], { color: '#133E87', weight: 4, dashArray: '5, 10' }).addTo(map);
                        map.fitBounds(fallbackPoly.getBounds(), { padding: [25, 25] });
                    });
            </script>
        </body>
        </html>
    """.trimIndent()

    AndroidView(
        modifier = modifier,
        factory = { ctx ->
            WebView(ctx).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = true
                    allowContentAccess = true
                    allowFileAccess = true
                    cacheMode = WebSettings.LOAD_DEFAULT
                }
                webViewClient = WebViewClient()
                loadDataWithBaseURL("https://basemaps.cartocdn.com", htmlContent, "text/html", "UTF-8", null)
            }
        }
    )
}