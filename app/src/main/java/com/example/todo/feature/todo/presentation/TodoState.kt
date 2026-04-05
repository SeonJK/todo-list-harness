package com.example.todo.feature.todo.presentation

import com.example.todo.domain.model.Todo
import com.example.todo.domain.model.TodoPriority
import java.time.LocalDateTime

data class TodoState(
    val items: List<Todo> = emptyList(),
    val title: String = "",
    val memo: String = "",
    val priority: TodoPriority = TodoPriority.MEDIUM,
    val dueDate: LocalDateTime? = null,
    val isAlarmEnabled: Boolean = false,
    val alarmTime: LocalDateTime? = null,
    val originalTitle: String = "",
    val originalMemo: String = "",
    val originalPriority: TodoPriority = TodoPriority.MEDIUM,
    val originalDueDate: LocalDateTime? = null,
    val originalIsAlarmEnabled: Boolean = false,
    val originalAlarmTime: LocalDateTime? = null,
    val editingTodoId: Long? = null,
    val isSaving: Boolean = false,
    val isLoadingEditor: Boolean = false
) {
    val canSave: Boolean
        get() = title.isNotBlank() && !isSaving

    val hasUnsavedChanges: Boolean
        get() = title != originalTitle ||
            memo != originalMemo ||
            priority != originalPriority ||
            dueDate != originalDueDate ||
            isAlarmEnabled != originalIsAlarmEnabled ||
            alarmTime != originalAlarmTime
}
