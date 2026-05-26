package org.pabgonzalez.growfolio

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform