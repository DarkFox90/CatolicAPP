package com.carlos.divinekey

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform