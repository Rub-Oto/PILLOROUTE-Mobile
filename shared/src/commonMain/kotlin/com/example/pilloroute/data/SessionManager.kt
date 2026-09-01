package com.example.pilloroute.data

object SessionManager {
    var token: String? = null
    var userName: String = "Operador"
    var userEmail: String = ""

    fun clear() {
        token = null
        userName = "Operador"
        userEmail = ""
    }
}