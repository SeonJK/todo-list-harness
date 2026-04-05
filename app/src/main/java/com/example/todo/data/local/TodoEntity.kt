package com.example.todo.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.todo.domain.model.Todo
import com.example.todo.domain.model.TodoPriority
import java.time.LocalDateTime

@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val memo: String,
    val isCompleted: Boolean,
    val priority: TodoPriority,
    val dueDate: LocalDateTime?,
    val isAlarmEnabled: Boolean,
    val alarmTime: LocalDateTime?
)

fun TodoEntity.toDomain(): Todo = Todo(
    id = id,
    title = title,
    memo = memo,
    isCompleted = isCompleted,
    priority = priority,
    dueDate = dueDate,
    isAlarmEnabled = isAlarmEnabled,
    alarmTime = alarmTime
)

fun Todo.toEntity(): TodoEntity = TodoEntity(
    id = id,
    title = title,
    memo = memo,
    isCompleted = isCompleted,
    priority = priority,
    dueDate = dueDate,
    isAlarmEnabled = isAlarmEnabled,
    alarmTime = alarmTime
)
