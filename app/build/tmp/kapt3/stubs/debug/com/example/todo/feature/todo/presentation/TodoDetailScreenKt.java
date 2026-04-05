package com.example.todo.feature.todo.presentation;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.navigation.NavController;
import com.example.todo.R;
import com.example.todo.domain.model.TodoPriority;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0003\u001a$\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\rH\u0003\u001a\u001a\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007\u001aD\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00030\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"DetailDueDateFormatter", "Ljava/time/format/DateTimeFormatter;", "DueDateSection", "", "dueDate", "Ljava/time/LocalDateTime;", "onPick", "Lkotlin/Function0;", "onClear", "PrioritySelector", "selected", "Lcom/example/todo/domain/model/TodoPriority;", "onPrioritySelected", "Lkotlin/Function1;", "TodoDetailRoute", "navController", "Landroidx/navigation/NavController;", "viewModel", "Lcom/example/todo/feature/todo/presentation/TodoViewModel;", "TodoDetailScreen", "state", "Lcom/example/todo/feature/todo/presentation/TodoState;", "snackbarHostState", "Landroidx/compose/material3/SnackbarHostState;", "onIntent", "Lcom/example/todo/feature/todo/presentation/TodoIntent;", "onNavigateBack", "modifier", "Landroidx/compose/ui/Modifier;", "app_debug"})
public final class TodoDetailScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final java.time.format.DateTimeFormatter DetailDueDateFormatter = null;
    
    @androidx.compose.runtime.Composable()
    public static final void TodoDetailRoute(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    com.example.todo.feature.todo.presentation.TodoViewModel viewModel) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void TodoDetailScreen(@org.jetbrains.annotations.NotNull()
    com.example.todo.feature.todo.presentation.TodoState state, @org.jetbrains.annotations.NotNull()
    androidx.compose.material3.SnackbarHostState snackbarHostState, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.example.todo.feature.todo.presentation.TodoIntent, kotlin.Unit> onIntent, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PrioritySelector(com.example.todo.domain.model.TodoPriority selected, kotlin.jvm.functions.Function1<? super com.example.todo.domain.model.TodoPriority, kotlin.Unit> onPrioritySelected) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DueDateSection(java.time.LocalDateTime dueDate, kotlin.jvm.functions.Function0<kotlin.Unit> onPick, kotlin.jvm.functions.Function0<kotlin.Unit> onClear) {
    }
}