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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0013H\u0016J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/example/todo/feature/todo/presentation/FakeTodoRepository;", "Lcom/example/todo/domain/repository/TodoRepository;", "initialTodos", "", "Lcom/example/todo/domain/model/Todo;", "(Ljava/util/List;)V", "nextId", "", "todos", "Lkotlinx/coroutines/flow/MutableStateFlow;", "currentTodos", "deleteTodo", "", "todo", "(Lcom/example/todo/domain/model/Todo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodoById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodos", "Lkotlinx/coroutines/flow/Flow;", "insertTodo", "updateTodo", "app_debugUnitTest"})
final class FakeTodoRepository implements com.example.todo.domain.repository.TodoRepository {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.example.todo.domain.model.Todo>> todos = null;
    private long nextId;
    
    public FakeTodoRepository(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.todo.domain.model.Todo> initialTodos) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.example.todo.domain.model.Todo>> getTodos() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getTodoById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.todo.domain.model.Todo> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object insertTodo(@org.jetbrains.annotations.NotNull()
    com.example.todo.domain.model.Todo todo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object updateTodo(@org.jetbrains.annotations.NotNull()
    com.example.todo.domain.model.Todo todo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object deleteTodo(@org.jetbrains.annotations.NotNull()
    com.example.todo.domain.model.Todo todo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.todo.domain.model.Todo> currentTodos() {
        return null;
    }
    
    public FakeTodoRepository() {
        super();
    }
}