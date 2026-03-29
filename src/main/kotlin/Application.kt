package com.example

import com.example.database.DatabaseFactory
import com.example.plugins.configureSerialization
import io.ktor.server.application.*
import kotlinx.coroutines.launch
import repository.RoutineService

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    DatabaseFactory.init()

    val routineService = RoutineService()
    launch {
        routineService.createInitialData()
    }
    configureSerialization()
    configureRouting()
}
