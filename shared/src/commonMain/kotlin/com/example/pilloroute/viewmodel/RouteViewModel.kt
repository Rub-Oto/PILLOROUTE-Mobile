package com.example.pilloroute.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.pilloroute.model.RouteInfo
import com.example.pilloroute.model.RoutePoint
import com.example.pilloroute.network.OsrmService
import com.example.pilloroute.repository.RouteRepository
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class SimpleList<T>(capacity: Int = 10) : List<T> {
    private var elements = arrayOfNulls<Any>(capacity)
    private var currentSize = 0

    override val size: Int
        get() = currentSize

    fun add(element: T) {
        if (currentSize == elements.size) {
            val newElements = arrayOfNulls<Any>(elements.size * 2 + 1)
            var i = 0
            while (i < currentSize) {
                newElements[i] = elements[i]
                i++
            }
            elements = newElements
        }
        elements[currentSize] = element
        currentSize++
    }

    @Suppress("UNCHECKED_CAST")
    override fun get(index: Int): T {
        if (index < 0 || index >= currentSize) {
            throw Exception("Índice fuera de rango: $index")
        }
        return elements[index] as T
    }

    override fun isEmpty(): Boolean = currentSize == 0

    override fun contains(element: T): Boolean = indexOf(element) >= 0

    override fun containsAll(elements: Collection<T>): Boolean {
        for (item in elements) {
            if (!contains(item)) return false
        }
        return true
    }

    override fun indexOf(element: T): Int {
        var i = 0
        while (i < currentSize) {
            if (elements[i] == element) return i
            i++
        }
        return -1
    }

    override fun lastIndexOf(element: T): Int {
        var i = currentSize - 1
        while (i >= 0) {
            if (elements[i] == element) return i
            i--
        }
        return -1
    }

    override fun iterator(): Iterator<T> = object : Iterator<T> {
        private var cursor = 0
        override fun hasNext(): Boolean = cursor < currentSize
        @Suppress("UNCHECKED_CAST")
        override fun next(): T {
            if (cursor >= currentSize) throw Exception("No hay más elementos")
            return elements[cursor++] as T
        }
    }

    override fun listIterator(): ListIterator<T> = listIterator(0)

    override fun listIterator(index: Int): ListIterator<T> = object : ListIterator<T> {
        private var cursor = index
        override fun hasNext(): Boolean = cursor < currentSize
        override fun hasPrevious(): Boolean = cursor > 0
        @Suppress("UNCHECKED_CAST")
        override fun next(): T {
            if (cursor >= currentSize) throw Exception("No hay más elementos")
            return elements[cursor++] as T
        }
        @Suppress("UNCHECKED_CAST")
        override fun previous(): T {
            if (cursor <= 0) throw Exception("No hay elementos anteriores")
            return elements[--cursor] as T
        }
        override fun nextIndex(): Int = cursor
        override fun previousIndex(): Int = cursor - 1
    }

    override fun subList(fromIndex: Int, toIndex: Int): List<T> {
        val sub = SimpleList<T>(toIndex - fromIndex)
        var i = fromIndex
        while (i < toIndex) {
            sub.add(get(i))
            i++
        }
        return sub
    }
}

data class RouteUiState(
    val isLoading: Boolean = false,
    val errorMessage: String = "",
    val route: RouteInfo? = null,
    val distanciaKm: Double = 0.0,
    val duracionMinutos: Int = 0,
    val puntos: List<RoutePoint> = SimpleList<RoutePoint>()
)

class RouteViewModel {

    private val repository = RouteRepository()

    private val scope = MainScope()

    var uiState by mutableStateOf(RouteUiState())
        private set

    fun cargarRuta() {

        uiState = uiState.copy(
            isLoading = true,
            errorMessage = ""
        )

        scope.launch {

            try {

                val route = repository.getAssignedRoute()

                val osrmResponse = OsrmService.obtenerRuta(
                    origenLatitud = route.latitudOrigen,
                    origenLongitud = route.longitudOrigen,
                    destinoLatitud = route.latitudDestino,
                    destinoLongitud = route.longitudDestino
                )

                val routesList = osrmResponse.routes

                if (routesList.size == 0) {

                    uiState = uiState.copy(
                        isLoading = false,
                        route = route,
                        errorMessage = "OSRM no encontró una ruta"
                    )

                    return@launch
                }

                val osrmRoute = routesList[0]

                val puntosRuta = SimpleList<RoutePoint>()
                val coords = osrmRoute.geometry.coordinates
                var index = 0
                val totalCoords = coords.size

                while (index < totalCoords) {
                    val coord = coords[index]
                    if (coord.size >= 2) {
                        puntosRuta.add(
                            RoutePoint(
                                latitude = coord[1],
                                longitude = coord[0]
                            )
                        )
                    }
                    index++
                }

                val distancia = ((osrmRoute.distance / 1000.0) * 10.0).toInt() / 10.0
                val duracion = (osrmRoute.duration / 60.0).toInt()

                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = "",
                    route = route,
                    distanciaKm = distancia,
                    duracionMinutos = duracion,
                    puntos = puntosRuta
                )

            } catch (exception: Exception) {

                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = "No se pudo cargar la ruta: " +
                            (exception.message ?: "Error desconocido")
                )
            }
        }
    }
}