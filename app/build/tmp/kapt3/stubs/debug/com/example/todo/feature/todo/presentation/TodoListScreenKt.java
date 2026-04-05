package com.example.todo.feature.todo.presentation;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.navigation.NavController;
import com.example.todo.R;
import com.example.todo.TodoDestination;
import com.example.todo.domain.model.Todo;
import com.example.todo.domain.model.TodoPriority;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0003\u001a\u0012\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0003\u001a\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0003\u001a,\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0003\u001a\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007\u001a6\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\u001c2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u001a\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003\u001a\u0015\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0003\u00a2\u0006\u0002\u0010#\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"DueDateFormatter", "Ljava/time/format/DateTimeFormatter;", "DismissibleTodoItem", "", "todo", "Lcom/example/todo/domain/model/Todo;", "onToggle", "Lkotlin/Function0;", "onClick", "onDelete", "EmptyTodoList", "modifier", "Landroidx/compose/ui/Modifier;", "PriorityBadge", "priority", "Lcom/example/todo/domain/model/TodoPriority;", "TodoItem", "TodoListRoute", "navController", "Landroidx/navigation/NavController;", "viewModel", "Lcom/example/todo/feature/todo/presentation/TodoViewModel;", "TodoListScreen", "state", "Lcom/example/todo/feature/todo/presentation/TodoState;", "snackbarHostState", "Landroidx/compose/material3/SnackbarHostState;", "onIntent", "Lkotlin/Function1;", "Lcom/example/todo/feature/todo/presentation/TodoIntent;", "TodoMetaRow", "dueDateColor", "Landroidx/compose/ui/graphics/Color;", "dueDate", "Ljava/time/LocalDateTime;", "(Ljava/time/LocalDateTime;)J", "app_debug"})
public final class TodoListScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.time.format.DateTimeFormatter DueDateFormatter = null;
    
    @androidx.compose.runtime.Composable()
    public static final void TodoListRoute(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    com.example.todo.feature.todo.presentation.TodoViewModel viewModel) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void TodoListScreen(@org.jetbrains.annotations.NotNull()
    com.example.todo.feature.todo.presentation.TodoState state, @org.jetbrains.annotations.NotNull()
    androidx.compose.material3.SnackbarHostState snackbarHostState, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.example.todo.feature.todo.presentation.TodoIntent, kotlin.Unit> onIntent, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void EmptyTodoList(androidx.compose.ui.Modifier modifier) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void DismissibleTodoItem(com.example.todo.domain.model.Todo todo, kotlin.jvm.functions.Function0<kotlin.Unit> onToggle, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, kotlin.jvm.functions.Function0<kotlin.Unit> onDelete) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TodoItem(com.example.todo.domain.model.Todo todo, kotlin.jvm.functions.Function0<kotlin.Unit> onToggle, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TodoMetaRow(com.example.todo.domain.model.Todo todo) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PriorityBadge(com.example.todo.domain.model.TodoPriority priority) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final long dueDateColor(java.time.LocalDateTime dueDate) {
        return 0L;
    }
}