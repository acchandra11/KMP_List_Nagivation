package com.example.kmplistdemo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform