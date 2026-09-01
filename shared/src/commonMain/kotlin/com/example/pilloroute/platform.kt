package com.example.pilloroute

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform