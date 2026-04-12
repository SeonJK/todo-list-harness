package com.example.todo.feature.settings.presentation

import com.example.todo.external.ExternalTodoProviderState

data class SettingsState(
    val providers: List<ExternalTodoProviderState> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
