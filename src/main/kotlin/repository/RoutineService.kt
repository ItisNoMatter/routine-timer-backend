package repository

import com.example.database.DatabaseFactory
import com.example.database.DatabaseFactory.dbQuery
import com.example.models.RoutineEntity
import com.example.models.RoutineResponse
import com.example.models.TaskEntity
import com.example.models.TaskResponse
import com.example.models.TenantEntity
import com.example.models.UserEntity

class RoutineService {
    suspend fun createInitialData() = DatabaseFactory.dbQuery {
        if (TenantEntity.count() > 0) {
            println("ℹ️ すでにデータが存在するため、初期化をスキップしました")
            return@dbQuery
        }

        // 1. テナント（塾）を作成
        val myTenant = TenantEntity.new {
            name = "ItIsNoMatter 予備校"
        }

        // 2. ユーザーを作成
        val myUser = UserEntity.new {
            name = "テスト生徒A"
            tenantId = myTenant.id
        }

        // 3. ルーティンを作成
        val myRoutine = RoutineEntity.new {
            name = "朝の計算トレーニング"
            tenantId = myTenant.id
            userId = myUser.id
        }

        // 4. タスクを作成
        TaskEntity.new {
            name = "100ます計算"
            seconds = 300
            announceRemainingTimeFlag = true
            orderIndex = 0
            routineId = myRoutine.id
            tenantId = myTenant.id
        }

        println("✅ 初期データの作成が完了しました: TenantID = ${myTenant.id.value}")
    }
    // RoutineService.kt の中に追加します

    suspend fun getAllRoutines(): List<RoutineResponse> = dbQuery {
        // RoutineEntityを全件取得して、Responseの形に変換する
        RoutineEntity.all().map { routine ->
            RoutineResponse(
                id = routine.id.value.toString(),
                name = routine.name,
                tasks = routine.tasks.map { task ->
                    TaskResponse(
                        id = task.id.value.toString(),
                        name = task.name,
                        seconds = task.seconds,
                        announceRemainingTimeFlag = task.announceRemainingTimeFlag,
                        orderIndex = task.orderIndex
                    )
                }.sortedBy { it.orderIndex }
            )
        }.toList()
    }
}