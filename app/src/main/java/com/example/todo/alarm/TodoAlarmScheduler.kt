package com.example.todo.alarm

import com.example.todo.domain.model.Todo

interface TodoAlarmScheduler {
    suspend fun sync(todo: Todo)
    suspend fun cancel(todoId: Long)
    suspend fun rescheduleAll()

    companion object {
        const val CHANNEL_ID = "todo_alarm_channel"
        const val EXTRA_TODO_ID = "extra_todo_id"
        const val EXTRA_TODO_TITLE = "extra_todo_title"
    }
}
