package com.example.presentation.routes

import io.ktor.server.response.respondText
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get



fun Routing.root() {
    get(path = "/"){
        call.respondText("yeah i'm done")
    }
    get(path = "/kerthana"){
        call.respondText("thanks for adopting ashoka in your yugma team")
    }
}