package com.example.todo.di

import android.content.Context
import androidx.room.Room
import com.example.todo.alarm.AndroidTodoAlarmScheduler
import com.example.todo.alarm.TodoAlarmScheduler
import com.example.todo.data.local.AppDatabase
import com.example.todo.data.local.TodoDao
import com.example.todo.data.repository.TodoRepositoryImpl
import com.example.todo.domain.repository.TodoRepository
import com.example.todo.external.ExternalTodoRepository
import com.example.todo.external.MicrosoftExternalTodoRepository
import dagger.Binds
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
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "todo-db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideTodoDao(database: AppDatabase): TodoDao = database.todoDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindTodoRepository(
        repositoryImpl: TodoRepositoryImpl
    ): TodoRepository

    @Binds
    abstract fun bindTodoAlarmScheduler(
        scheduler: AndroidTodoAlarmScheduler
    ): TodoAlarmScheduler

    @Binds
    abstract fun bindExternalTodoRepository(
        repository: MicrosoftExternalTodoRepository
    ): ExternalTodoRepository
}
