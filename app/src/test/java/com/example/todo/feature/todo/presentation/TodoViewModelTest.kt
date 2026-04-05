package com.example.todo.feature.todo.presentation

import androidx.lifecycle.SavedStateHandle
import com.example.todo.MainDispatcherRule
import com.example.todo.R
import com.example.todo.alarm.TodoAlarmScheduler
import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.TodoRepository
import com.example.todo.domain.usecase.AddTodoUseCase
import com.example.todo.domain.usecase.DeleteTodoUseCase
import com.example.todo.domain.usecase.GetTodoByIdUseCase
import com.example.todo.domain.usecase.GetTodosUseCase
import com.example.todo.domain.usecase.ToggleTodoCompleteUseCase
import com.example.todo.domain.usecase.UpdateTodoUseCase
import java.time.LocalDateTime
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TodoViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `saveTodo adds trimmed item and emits navigate back`() = runTest {
        val repository = FakeTodoRepository()
        val viewModel = createViewModel(repository)
        val effectDeferred = async { viewModel.effect.first() }

        viewModel.handleIntent(TodoIntent.UpdateTitle("  새 할 일  "))
        viewModel.handleIntent(TodoIntent.UpdateMemo("  메모  "))
        viewModel.handleIntent(TodoIntent.SaveTodo)
        advanceUntilIdle()

        assertEquals(1, repository.currentTodos().size)
        assertEquals("새 할 일", repository.currentTodos().first().title)
        assertEquals("메모", repository.currentTodos().first().memo)
        assertEquals(TodoEffect.NavigateBack, effectDeferred.await())
    }

    @Test
    fun `delete then undo restores the item`() = runTest {
        val repository = FakeTodoRepository(
            initialTodos = listOf(Todo(id = 1L, title = "삭제 대상"))
        )
        val viewModel = createViewModel(repository)
        val effectDeferred = async { viewModel.effect.first() }

        viewModel.handleIntent(TodoIntent.DeleteTodo(repository.currentTodos().first()))
        advanceUntilIdle()

        assertTrue(repository.currentTodos().isEmpty())
        val effect = effectDeferred.await() as TodoEffect.ShowMessage
        assertEquals(R.string.deleted_message, effect.message.resId)
        assertEquals(TodoViewModel.ACTION_UNDO_DELETE, effect.actionId)

        viewModel.handleIntent(TodoIntent.UndoDelete)
        advanceUntilIdle()

        assertEquals(1, repository.currentTodos().size)
        assertEquals("삭제 대상", repository.currentTodos().first().title)
    }

    @Test
    fun `blank title cannot be saved`() = runTest {
        val repository = FakeTodoRepository()
        val viewModel = createViewModel(repository)

        viewModel.handleIntent(TodoIntent.UpdateTitle("   "))
        viewModel.handleIntent(TodoIntent.SaveTodo)
        advanceUntilIdle()

        assertTrue(repository.currentTodos().isEmpty())
        assertFalse(viewModel.state.value.canSave)
    }

    @Test
    fun `saveTodo persists priority and due date`() = runTest {
        val repository = FakeTodoRepository()
        val viewModel = createViewModel(repository)
        val dueDate = LocalDateTime.of(2026, 4, 7, 9, 30)

        viewModel.handleIntent(TodoIntent.UpdateTitle("일정"))
        viewModel.handleIntent(TodoIntent.UpdatePriority(com.example.todo.domain.model.TodoPriority.HIGH))
        viewModel.handleIntent(TodoIntent.UpdateDueDate(dueDate))
        viewModel.handleIntent(TodoIntent.SaveTodo)
        advanceUntilIdle()

        val saved = repository.currentTodos().first()
        assertEquals(com.example.todo.domain.model.TodoPriority.HIGH, saved.priority)
        assertEquals(dueDate, saved.dueDate)
    }

    private fun createViewModel(repository: FakeTodoRepository): TodoViewModel {
        val updateTodoUseCase = UpdateTodoUseCase(repository)
        return TodoViewModel(
            savedStateHandle = SavedStateHandle(),
            getTodosUseCase = GetTodosUseCase(repository),
            getTodoByIdUseCase = GetTodoByIdUseCase(repository),
            addTodoUseCase = AddTodoUseCase(repository),
            updateTodoUseCase = updateTodoUseCase,
            deleteTodoUseCase = DeleteTodoUseCase(repository),
            toggleTodoCompleteUseCase = ToggleTodoCompleteUseCase(updateTodoUseCase),
            alarmScheduler = NoOpAlarmScheduler()
        )
    }
}

private class NoOpAlarmScheduler : TodoAlarmScheduler {
    override suspend fun sync(todo: Todo) = Unit

    override suspend fun cancel(todoId: Long) = Unit

    override suspend fun rescheduleAll() = Unit
}

private class FakeTodoRepository(
    initialTodos: List<Todo> = emptyList()
) : TodoRepository {
    private val todos = MutableStateFlow(initialTodos)
    private var nextId = (initialTodos.maxOfOrNull { it.id } ?: 0L) + 1L

    override fun getTodos(): Flow<List<Todo>> = todos

    override suspend fun getTodoById(id: Long): Todo? = todos.value.firstOrNull { it.id == id }

    override suspend fun insertTodo(todo: Todo): Long {
        val inserted = todo.copy(id = if (todo.id == 0L) nextId++ else todo.id)
        todos.value = listOf(inserted) + todos.value
        return inserted.id
    }

    override suspend fun updateTodo(todo: Todo) {
        todos.value = todos.value.map { if (it.id == todo.id) todo else it }
    }

    override suspend fun deleteTodo(todo: Todo) {
        todos.value = todos.value.filterNot { it.id == todo.id }
    }

    fun currentTodos(): List<Todo> = todos.value
}
