package com.example.todo.feature.todo.presentation

import com.example.todo.domain.model.Todo
import com.example.todo.domain.model.TodoPriority
import java.time.LocalDateTime

sealed interface TodoIntent {
    data object OpenAdd : TodoIntent
    data class OpenEdit(val todoId: Long) : TodoIntent
    data class UpdateTitle(val title: String) : TodoIntent
    data class UpdateMemo(val memo: String) : TodoIntent
    data class UpdatePriority(val priority: TodoPriority) : TodoIntent
    data class UpdateDueDate(val dueDate: LocalDateTime?) : TodoIntent
    data class UpdateAlarmEnabled(val enabled: Boolean) : TodoIntent
    data class UpdateAlarmTime(val alarmTime: LocalDateTime?) : TodoIntent
    data object SaveTodo : TodoIntent
    data class ToggleCompletion(val todo: Todo) : TodoIntent
    data class DeleteTodo(val todo: Todo) : TodoIntent
    data object UndoDelete : TodoIntent
}
