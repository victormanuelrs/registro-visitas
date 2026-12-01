package com.example.librovisitas

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform