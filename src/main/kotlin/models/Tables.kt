package com.example.models

import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.ReferenceOption

object Tenants : UUIDTable("tenants") {
    val name = varchar("name", 255)
}

object Users : UUIDTable("users") {
    val tenantId = reference("tenant_id", Tenants, onDelete = ReferenceOption.CASCADE)
    val name = varchar("name", 255)
}

object Routines : UUIDTable("routines") {
    val tenantId = reference("tenant_id", Tenants, onDelete = ReferenceOption.CASCADE)
    val userId = reference("user_id", Users, onDelete = ReferenceOption.CASCADE)
    val name = varchar("name", 255)
}

object Tasks : UUIDTable("tasks") {
    val tenantId = reference("tenant_id", Tenants, onDelete = ReferenceOption.CASCADE)
    val routineId = reference("routine_id", Routines, onDelete = ReferenceOption.CASCADE)
    val name = varchar("name", 255)
    val seconds = integer("seconds")
    val announceRemainingTimeFlag = bool("announce_remaining_time_flag").default(true)
    val orderIndex = integer("order_index").default(0)
}