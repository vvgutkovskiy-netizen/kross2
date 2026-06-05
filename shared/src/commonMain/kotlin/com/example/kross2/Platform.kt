package com.example.kross2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform