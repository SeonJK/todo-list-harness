package com.example.todo.domain.usecase

import com.example.todo.domain.repository.TodoRepository
import javax.inject.Inject

class GetTodosUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    operator fun invoke() = repository.getTodos()
}
