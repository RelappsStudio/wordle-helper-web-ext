package com.relapps.wordlehelper

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform