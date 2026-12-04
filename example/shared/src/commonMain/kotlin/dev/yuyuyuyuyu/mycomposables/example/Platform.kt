package dev.yuyuyuyuyu.mycomposables.example

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
