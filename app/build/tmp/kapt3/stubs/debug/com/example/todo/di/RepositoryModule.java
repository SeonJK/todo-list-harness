package com.example.todo.di;

import android.content.Context;
import androidx.room.Room;
import com.example.todo.alarm.AndroidTodoAlarmScheduler;
import com.example.todo.alarm.TodoAlarmScheduler;
import com.example.todo.data.local.AppDatabase;
import com.example.todo.data.local.TodoDao;
import com.example.todo.data.repository.TodoRepositoryImpl;
import com.example.todo.domain.repository.TodoRepository;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\'\u00a8\u0006\u000b"}, d2 = {"Lcom/example/todo/di/RepositoryModule;", "", "()V", "bindTodoAlarmScheduler", "Lcom/example/todo/alarm/TodoAlarmScheduler;", "scheduler", "Lcom/example/todo/alarm/AndroidTodoAlarmScheduler;", "bindTodoRepository", "Lcom/example/todo/domain/repository/TodoRepository;", "repositoryImpl", "Lcom/example/todo/data/repository/TodoRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class RepositoryModule {
    
    public RepositoryModule() {
        super();
    }
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.todo.domain.repository.TodoRepository bindTodoRepository(@org.jetbrains.annotations.NotNull()
    com.example.todo.data.repository.TodoRepositoryImpl repositoryImpl);
    
    @dagger.Binds()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.todo.alarm.TodoAlarmScheduler bindTodoAlarmScheduler(@org.jetbrains.annotations.NotNull()
    com.example.todo.alarm.AndroidTodoAlarmScheduler scheduler);
}