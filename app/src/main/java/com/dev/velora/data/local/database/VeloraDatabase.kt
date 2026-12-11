package com.dev.velora.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.dev.velora.data.local.dao.TaskDao
import com.dev.velora.data.local.entity.TaskEntity

@Database(
    entities = [TaskEntity::class],
    version = 1,
    exportSchema = false
)
abstract class VeloraDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    companion object {
        const val DATABASE_NAME = "velora_database"
    }
}
