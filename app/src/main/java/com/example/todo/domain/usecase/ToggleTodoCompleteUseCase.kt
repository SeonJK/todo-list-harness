package com.example.todo.domain.usecase

import com.example.todo.domain.model.Todo
import javax.inject.Inject

class ToggleTodoCompleteUseCase @Inject constructor(
    private val updateTodoUseCase: UpdateTodoUseCase
) {
    suspend operator fun invoke(todo: Todo) {
        updateTodoUseCase(todo.copy(isCompleted = !todo.isCompleted))
    }
}
