package com.example.todo.feature.todo.presentation;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.example.todo.R;
import com.example.todo.alarm.TodoAlarmScheduler;
import com.example.todo.domain.model.Todo;
import com.example.todo.domain.model.TodoPriority;
import com.example.todo.domain.usecase.AddTodoUseCase;
import com.example.todo.domain.usecase.DeleteTodoUseCase;
import com.example.todo.domain.usecase.GetTodoByIdUseCase;
import com.example.todo.domain.usecase.GetTodosUseCase;
import com.example.todo.domain.usecase.ToggleTodoCompleteUseCase;
import com.example.todo.domain.usecase.UpdateTodoUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 02\u00020\u0001:\u00010BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001eH\u0002J\u0010\u0010&\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\u000e\u0010\'\u001a\u00020$2\u0006\u0010(\u001a\u00020)J\u0010\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020$H\u0002J\u0010\u0010.\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001eH\u0002J\b\u0010/\u001a\u00020$H\u0002R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180 \u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2 = {"Lcom/example/todo/feature/todo/presentation/TodoViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "getTodosUseCase", "Lcom/example/todo/domain/usecase/GetTodosUseCase;", "getTodoByIdUseCase", "Lcom/example/todo/domain/usecase/GetTodoByIdUseCase;", "addTodoUseCase", "Lcom/example/todo/domain/usecase/AddTodoUseCase;", "updateTodoUseCase", "Lcom/example/todo/domain/usecase/UpdateTodoUseCase;", "deleteTodoUseCase", "Lcom/example/todo/domain/usecase/DeleteTodoUseCase;", "toggleTodoCompleteUseCase", "Lcom/example/todo/domain/usecase/ToggleTodoCompleteUseCase;", "alarmScheduler", "Lcom/example/todo/alarm/TodoAlarmScheduler;", "(Landroidx/lifecycle/SavedStateHandle;Lcom/example/todo/domain/usecase/GetTodosUseCase;Lcom/example/todo/domain/usecase/GetTodoByIdUseCase;Lcom/example/todo/domain/usecase/AddTodoUseCase;Lcom/example/todo/domain/usecase/UpdateTodoUseCase;Lcom/example/todo/domain/usecase/DeleteTodoUseCase;Lcom/example/todo/domain/usecase/ToggleTodoCompleteUseCase;Lcom/example/todo/alarm/TodoAlarmScheduler;)V", "_effect", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/example/todo/feature/todo/presentation/TodoEffect;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/todo/feature/todo/presentation/TodoState;", "effect", "Lkotlinx/coroutines/flow/SharedFlow;", "getEffect", "()Lkotlinx/coroutines/flow/SharedFlow;", "lastDeletedTodo", "Lcom/example/todo/domain/model/Todo;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteTodo", "", "todo", "emitEffect", "handleIntent", "intent", "Lcom/example/todo/feature/todo/presentation/TodoIntent;", "loadTodo", "todoId", "", "saveTodo", "toggleCompletion", "undoDelete", "Companion", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class TodoViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.todo.domain.usecase.GetTodoByIdUseCase getTodoByIdUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.todo.domain.usecase.AddTodoUseCase addTodoUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.todo.domain.usecase.UpdateTodoUseCase updateTodoUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.todo.domain.usecase.DeleteTodoUseCase deleteTodoUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.todo.domain.usecase.ToggleTodoCompleteUseCase toggleTodoCompleteUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.todo.alarm.TodoAlarmScheduler alarmScheduler = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.todo.feature.todo.presentation.TodoState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.todo.feature.todo.presentation.TodoState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableSharedFlow<com.example.todo.feature.todo.presentation.TodoEffect> _effect = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.SharedFlow<com.example.todo.feature.todo.presentation.TodoEffect> effect = null;
    @org.jetbrains.annotations.Nullable()
    private com.example.todo.domain.model.Todo lastDeletedTodo;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_UNDO_DELETE = "undo_delete";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.todo.feature.todo.presentation.TodoViewModel.Companion Companion = null;
    
    @javax.inject.Inject()
    public TodoViewModel(@org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.usecase.GetTodosUseCase getTodosUseCase, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.usecase.GetTodoByIdUseCase getTodoByIdUseCase, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.usecase.AddTodoUseCase addTodoUseCase, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.usecase.UpdateTodoUseCase updateTodoUseCase, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.usecase.DeleteTodoUseCase deleteTodoUseCase, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.usecase.ToggleTodoCompleteUseCase toggleTodoCompleteUseCase, @org.jetbrains.annotations.NotNull()
    com.example.todo.alarm.TodoAlarmScheduler alarmScheduler) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.todo.feature.todo.presentation.TodoState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.SharedFlow<com.example.todo.feature.todo.presentation.TodoEffect> getEffect() {
        return null;
    }
    
    public final void handleIntent(@org.jetbrains.annotations.NotNull()
    com.example.todo.feature.todo.presentation.TodoIntent intent) {
    }
    
    private final void loadTodo(long todoId) {
    }
    
    private final void saveTodo() {
    }
    
    private final void toggleCompletion(com.example.todo.domain.model.Todo todo) {
    }
    
    private final void deleteTodo(com.example.todo.domain.model.Todo todo) {
    }
    
    private final void undoDelete() {
    }
    
    private final void emitEffect(com.example.todo.feature.todo.presentation.TodoEffect effect) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/example/todo/feature/todo/presentation/TodoViewModel$Companion;", "", "()V", "ACTION_UNDO_DELETE", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}