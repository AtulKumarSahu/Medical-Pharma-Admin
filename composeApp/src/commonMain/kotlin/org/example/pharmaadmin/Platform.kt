package org.example.pharmaadmin

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform