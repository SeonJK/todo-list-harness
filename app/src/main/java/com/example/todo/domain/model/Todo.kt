package com.example.todo.domain.model

import java.time.LocalDateTime

data class Todo(
    val id: Long = 0L,
    val title: String,
    val memo: String = "",
    val isCompleted: Boolean = false,
    val priority: TodoPriority = TodoPriority.MEDIUM,
    val dueDate: LocalDateTime? = null
)

enum class TodoPriority {
    HIGH,
    MEDIUM,
    LOW
}
