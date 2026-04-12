package com.example.todo.external

import android.app.Activity
import kotlinx.coroutines.flow.StateFlow

interface ExternalTodoRepository {
    val state: StateFlow<ExternalTodoState>

    suspend fun connectMicrosoft(activity: Activity)

    suspend fun disconnectMicrosoft()

    suspend fun refreshMicrosoftTasks()
}
