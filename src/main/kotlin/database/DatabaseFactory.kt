package com.example.database

import com.example.models.* // 先ほど作ったTenants, Usersなど
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseFactory {
    fun init() {
        // ① データベース接続の設定（HikariCPという高速な接続プールを使います）
        val config = HikariConfig().apply {
            driverClassName = "org.postgresql.Driver"
            // Docker Composeで設定した値と合わせます
            jdbcUrl = "jdbc:postgresql://localhost:5432/multi_tenant_db"
            username = "tenant_admin"
            password = "password123"
            maximumPoolSize = 3
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
            validate()
        }
        val dataSource = HikariDataSource(config)
        Database.connect(dataSource)

        // ② アプリ起動時にテーブルを自動生成（Schema as Code!）
        transaction {
            SchemaUtils.create(Tenants, Users, Routines, Tasks)
        }
    }

    // ③ コルーチンの中で安全にDB操作をするためのヘルパー関数
    suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }
}