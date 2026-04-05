package com.example.todo.domain.usecase

import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class ToggleTodoCompleteUseCaseTest {
    @Test
    fun `invoke toggles completion state before update`() = runTest {
        val repository = RecordingTodoRepository()
        val updateTodoUseCase = UpdateTodoUseCase(repository)
        val useCase = ToggleTodoCompleteUseCase(updateTodoUseCase)
        val todo = Todo(id = 1L, title = "테스트", isCompleted = false)

        useCase(todo)

        assertEquals(todo.copy(isCompleted = true), repository.updatedTodo)
    }
}

private class RecordingTodoRepository : TodoRepository {
    var updatedTodo: Todo? = null

    override fun getTodos(): Flow<List<Todo>> = emptyFlow()

    override suspend fun getTodoById(id: Long): Todo? = null

    override suspend fun insertTodo(todo: Todo): Long = 0L

    override suspend fun updateTodo(todo: Todo) {
        updatedTodo = todo
    }

    override suspend fun deleteTodo(todo: Todo) = Unit
}
