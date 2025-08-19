package com.example
import com.example.presentation.config.configureLogging
import com.example.presentation.config.configureRouting
import com.example.presentation.config.serialization
import io.ktor.server.application.*


fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    serialization()
    configureRouting()
    configureLogging()
}



