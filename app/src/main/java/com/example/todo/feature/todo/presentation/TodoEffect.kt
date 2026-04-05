package com.example.todo.feature.todo.presentation

sealed interface TodoEffect {
    data object NavigateToAdd : TodoEffect
    data class NavigateToEdit(val todoId: Long) : TodoEffect
    data object NavigateBack : TodoEffect
    data class ShowMessage(
        val message: UiMessage,
        val actionLabel: UiText? = null,
        val actionId: String? = null
    ) : TodoEffect
}

data class UiMessage(val resId: Int)

data class UiText(val resId: Int)
