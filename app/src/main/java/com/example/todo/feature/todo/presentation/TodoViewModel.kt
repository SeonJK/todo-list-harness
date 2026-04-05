package com.example.todo.feature.todo.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo.R
import com.example.todo.alarm.TodoAlarmScheduler
import com.example.todo.domain.model.Todo
import com.example.todo.domain.model.TodoPriority
import com.example.todo.domain.usecase.AddTodoUseCase
import com.example.todo.domain.usecase.DeleteTodoUseCase
import com.example.todo.domain.usecase.GetTodoByIdUseCase
import com.example.todo.domain.usecase.GetTodosUseCase
import com.example.todo.domain.usecase.ToggleTodoCompleteUseCase
import com.example.todo.domain.usecase.UpdateTodoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class TodoViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    getTodosUseCase: GetTodosUseCase,
    private val getTodoByIdUseCase: GetTodoByIdUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase,
    private val toggleTodoCompleteUseCase: ToggleTodoCompleteUseCase,
    private val alarmScheduler: TodoAlarmScheduler
) : ViewModel() {
    private val _state = MutableStateFlow(TodoState())
    val state: StateFlow<TodoState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<TodoEffect>()
    val effect: SharedFlow<TodoEffect> = _effect.asSharedFlow()

    private var lastDeletedTodo: Todo? = null

    init {
        viewModelScope.launch {
            getTodosUseCase().collect { todos ->
                _state.update { it.copy(items = todos) }
            }
        }

        val todoId = savedStateHandle.get<Long>("todoId")
        if (todoId != null) {
            loadTodo(todoId)
        }
    }

    fun handleIntent(intent: TodoIntent) {
        when (intent) {
            TodoIntent.OpenAdd -> emitEffect(TodoEffect.NavigateToAdd)
            is TodoIntent.OpenEdit -> emitEffect(TodoEffect.NavigateToEdit(intent.todoId))
            is TodoIntent.UpdateTitle -> {
                _state.update { it.copy(title = intent.title.take(200)) }
            }
            is TodoIntent.UpdateMemo -> {
                _state.update { it.copy(memo = intent.memo.take(1000)) }
            }
            is TodoIntent.UpdatePriority -> {
                _state.update { it.copy(priority = intent.priority) }
            }
            is TodoIntent.UpdateDueDate -> {
                _state.update { it.copy(dueDate = intent.dueDate) }
            }
            is TodoIntent.UpdateAlarmEnabled -> {
                _state.update {
                    it.copy(
                        isAlarmEnabled = intent.enabled,
                        alarmTime = if (intent.enabled) it.alarmTime else null
                    )
                }
            }
            is TodoIntent.UpdateAlarmTime -> {
                _state.update {
                    it.copy(
                        alarmTime = intent.alarmTime,
                        isAlarmEnabled = intent.alarmTime != null || it.isAlarmEnabled
                    )
                }
            }
            TodoIntent.SaveTodo -> saveTodo()
            is TodoIntent.ToggleCompletion -> toggleCompletion(intent.todo)
            is TodoIntent.DeleteTodo -> deleteTodo(intent.todo)
            TodoIntent.UndoDelete -> undoDelete()
        }
    }

    private fun loadTodo(todoId: Long) {
        viewModelScope.launch {
            _state.update { it.copy(isLoadingEditor = true) }
            val todo = getTodoByIdUseCase(todoId)
            if (todo == null) {
                _state.update { it.copy(isLoadingEditor = false) }
                emitEffect(TodoEffect.NavigateBack)
                return@launch
            }

            _state.update {
                it.copy(
                    title = todo.title,
                    memo = todo.memo,
                    originalTitle = todo.title,
                    originalMemo = todo.memo,
                    priority = todo.priority,
                    dueDate = todo.dueDate,
                    isAlarmEnabled = todo.isAlarmEnabled,
                    alarmTime = todo.alarmTime,
                    originalPriority = todo.priority,
                    originalDueDate = todo.dueDate,
                    originalIsAlarmEnabled = todo.isAlarmEnabled,
                    originalAlarmTime = todo.alarmTime,
                    editingTodoId = todo.id,
                    isLoadingEditor = false
                )
            }
        }
    }

    private fun saveTodo() {
        val current = _state.value
        val trimmedTitle = current.title.trim()
        val trimmedMemo = current.memo.trim()

        if (trimmedTitle.isBlank()) {
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isSaving = true) }
            runCatching {
                val todo = Todo(
                    id = current.editingTodoId ?: 0L,
                    title = trimmedTitle,
                    memo = trimmedMemo,
                    isCompleted = false,
                    priority = current.priority,
                    dueDate = current.dueDate,
                    isAlarmEnabled = current.isAlarmEnabled,
                    alarmTime = current.alarmTime
                )

                val savedTodo = if (current.editingTodoId == null) {
                    val newId = addTodoUseCase(todo)
                    todo.copy(id = newId)
                } else {
                    val previous = getTodoByIdUseCase(current.editingTodoId)
                    todo.copy(isCompleted = previous?.isCompleted ?: false).also {
                        updateTodoUseCase(it)
                    }
                }
                alarmScheduler.sync(savedTodo)
            }.onSuccess {
                _state.update {
                    it.copy(
                        isSaving = false,
                        originalTitle = trimmedTitle,
                        originalMemo = trimmedMemo,
                        originalPriority = current.priority,
                        originalDueDate = current.dueDate,
                        originalIsAlarmEnabled = current.isAlarmEnabled,
                        originalAlarmTime = current.alarmTime
                    )
                }
                emitEffect(TodoEffect.NavigateBack)
            }.onFailure {
                _state.update { it.copy(isSaving = false) }
                emitEffect(TodoEffect.ShowMessage(UiMessage(R.string.save_failed)))
            }
        }
    }

    private fun toggleCompletion(todo: Todo) {
        viewModelScope.launch {
            val updatedTodo = todo.copy(isCompleted = !todo.isCompleted)
            toggleTodoCompleteUseCase(todo)
            if (updatedTodo.isCompleted) {
                alarmScheduler.cancel(todo.id)
            } else {
                alarmScheduler.sync(updatedTodo)
            }
        }
    }

    private fun deleteTodo(todo: Todo) {
        viewModelScope.launch {
            deleteTodoUseCase(todo)
            alarmScheduler.cancel(todo.id)
            lastDeletedTodo = todo
            emitEffect(
                TodoEffect.ShowMessage(
                    message = UiMessage(R.string.deleted_message),
                    actionLabel = UiText(R.string.undo),
                    actionId = ACTION_UNDO_DELETE
                )
            )
        }
    }

    private fun undoDelete() {
        val todo = lastDeletedTodo ?: return
        viewModelScope.launch {
            val restoredTodo = todo.copy(id = 0L)
            val newId = addTodoUseCase(restoredTodo)
            alarmScheduler.sync(restoredTodo.copy(id = newId))
            lastDeletedTodo = null
        }
    }

    private fun emitEffect(effect: TodoEffect) {
        viewModelScope.launch {
            _effect.emit(effect)
        }
    }

    companion object {
        const val ACTION_UNDO_DELETE = "undo_delete"
    }
}
