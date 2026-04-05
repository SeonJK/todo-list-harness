package com.example.todo.feature.todo.presentation;

import androidx.lifecycle.SavedStateHandle;
import com.example.todo.MainDispatcherRule;
import com.example.todo.R;
import com.example.todo.alarm.TodoAlarmScheduler;
import com.example.todo.domain.model.Todo;
import com.example.todo.domain.repository.TodoRepository;
import com.example.todo.domain.usecase.AddTodoUseCase;
import com.example.todo.domain.usecase.DeleteTodoUseCase;
import com.example.todo.domain.usecase.GetTodoByIdUseCase;
import com.example.todo.domain.usecase.GetTodosUseCase;
import com.example.todo.domain.usecase.ToggleTodoCompleteUseCase;
import com.example.todo.domain.usecase.UpdateTodoUseCase;
import java.time.LocalDateTime;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.Flow;
import org.junit.Rule;
import org.junit.Test;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\f\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\f\u0010\u000e\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\u000f\u001a\u00060\bj\u0002`\tH\u0007J\f\u0010\u0010\u001a\u00060\bj\u0002`\tH\u0007R\u0013\u0010\u0003\u001a\u00020\u00048G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/example/todo/feature/todo/presentation/TodoViewModelTest;", "", "()V", "mainDispatcherRule", "Lcom/example/todo/MainDispatcherRule;", "getMainDispatcherRule", "()Lcom/example/todo/MainDispatcherRule;", "blank title cannot be saved", "", "Lkotlinx/coroutines/test/TestResult;", "createViewModel", "Lcom/example/todo/feature/todo/presentation/TodoViewModel;", "repository", "Lcom/example/todo/feature/todo/presentation/FakeTodoRepository;", "delete then undo restores the item", "saveTodo adds trimmed item and emits navigate back", "saveTodo persists priority and due date", "app_debugUnitTest"})
@kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
public final class TodoViewModelTest {
    @org.jetbrains.annotations.NotNull()
    private final com.example.todo.MainDispatcherRule mainDispatcherRule = null;
    
    public TodoViewModelTest() {
        super();
    }
    
    @org.junit.Rule()
    @org.jetbrains.annotations.NotNull()
    public final com.example.todo.MainDispatcherRule getMainDispatcherRule() {
        return null;
    }
    
    private final com.example.todo.feature.todo.presentation.TodoViewModel createViewModel(com.example.todo.feature.todo.presentation.FakeTodoRepository repository) {
        return null;
    }
}