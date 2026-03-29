package com.example.models

import kotlinx.serialization.Serializable

@Serializable
data class RoutineResponse(
    val id: String,
    val name: String,
    val tasks: List<TaskResponse>
)

@Serializable
data class TaskResponse(
    val id: String,
    val name: String,
    val seconds: Int,
    val announceRemainingTimeFlag: Boolean,
    val orderIndex: Int
)