package com.example.todo.domain.usecase;

import com.example.todo.domain.model.Todo;
import com.example.todo.domain.repository.TodoRepository;
import kotlinx.coroutines.flow.Flow;
import org.junit.Test;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u0012H\u0016J\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0016"}, d2 = {"Lcom/example/todo/domain/usecase/RecordingTodoRepository;", "Lcom/example/todo/domain/repository/TodoRepository;", "()V", "updatedTodo", "Lcom/example/todo/domain/model/Todo;", "getUpdatedTodo", "()Lcom/example/todo/domain/model/Todo;", "setUpdatedTodo", "(Lcom/example/todo/domain/model/Todo;)V", "deleteTodo", "", "todo", "(Lcom/example/todo/domain/model/Todo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodoById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodos", "Lkotlinx/coroutines/flow/Flow;", "", "insertTodo", "updateTodo", "app_debugUnitTest"})
final class RecordingTodoRepository implements com.example.todo.domain.repository.TodoRepository {
    @org.jetbrains.annotations.Nullable()
    private com.example.todo.domain.model.Todo updatedTodo;
    
    public RecordingTodoRepository() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.todo.domain.model.Todo getUpdatedTodo() {
        return null;
    }
    
    public final void setUpdatedTodo(@org.jetbrains.annotations.Nullable()
    com.example.todo.domain.model.Todo p0) {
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
}