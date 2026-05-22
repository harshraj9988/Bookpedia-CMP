package org.example.bookpedia

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform