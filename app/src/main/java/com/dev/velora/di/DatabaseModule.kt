package com.dev.velora.di

import android.content.Context
import androidx.room.Room
import com.dev.velora.data.local.dao.TaskDao
import com.dev.velora.data.local.database.VeloraDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideVeloraDatabase(
        @ApplicationContext context: Context
    ): VeloraDatabase {
        return Room.databaseBuilder(
            context,
            VeloraDatabase::class.java,
            VeloraDatabase.DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideTaskDao(database: VeloraDatabase): TaskDao {
        return database.taskDao()
    }
}
