package com.thadd.kmplab

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform