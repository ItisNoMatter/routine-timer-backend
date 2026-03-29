package com.example

import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.sql.Connection
import java.sql.DriverManager
import org.jetbrains.exposed.sql.*
import repository.RoutineService

fun Application.configureRouting() {
    val routineService = RoutineService()
    routing {
        get("/routines") {
            val routines = routineService.getAllRoutines()
            call.respond(routines) // JSONとして自動で返却される
        }
    }
}
