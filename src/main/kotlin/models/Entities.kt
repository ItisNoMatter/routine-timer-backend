package com.example.models

import org.jetbrains.exposed.dao.UUIDEntity
import org.jetbrains.exposed.dao.UUIDEntityClass
import org.jetbrains.exposed.dao.id.EntityID
import java.util.UUID

class TenantEntity(id: EntityID<UUID>) : UUIDEntity(id) {
    companion object : UUIDEntityClass<TenantEntity>(Tenants)
    var name by Tenants.name
}

class UserEntity(id: EntityID<UUID>) : UUIDEntity(id) {
    companion object : UUIDEntityClass<UserEntity>(Users)
    var name by Users.name
    var tenantId by Users.tenantId
}

class RoutineEntity(id: EntityID<UUID>) : UUIDEntity(id) {
    companion object : UUIDEntityClass<RoutineEntity>(Routines)

    var name by Routines.name
    var tenantId by Routines.tenantId
    var userId by Routines.userId

    val tasks get() = TaskEntity.find { Tasks.routineId eq id }
}

class TaskEntity(id: EntityID<UUID>) : UUIDEntity(id) {
    companion object : UUIDEntityClass<TaskEntity>(Tasks)

    var name by Tasks.name
    var seconds by Tasks.seconds
    var announceRemainingTimeFlag by Tasks.announceRemainingTimeFlag
    var orderIndex by Tasks.orderIndex

    var routineId by Tasks.routineId
    var tenantId by Tasks.tenantId
}