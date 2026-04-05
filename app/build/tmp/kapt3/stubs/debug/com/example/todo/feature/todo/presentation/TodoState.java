package com.example.todo.feature.todo.presentation;

import com.example.todo.domain.model.Todo;
import com.example.todo.domain.model.TodoPriority;
import java.time.LocalDateTime;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00b5\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\r\u00a2\u0006\u0002\u0010\u0019J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u00103\u001a\u00020\tH\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\t\u00105\u001a\u00020\rH\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\t\u00108\u001a\u00020\rH\u00c6\u0003J\t\u00109\u001a\u00020\rH\u00c6\u0003J\t\u0010:\u001a\u00020\u0006H\u00c6\u0003J\t\u0010;\u001a\u00020\u0006H\u00c6\u0003J\t\u0010<\u001a\u00020\tH\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\t\u0010>\u001a\u00020\rH\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\t\u0010@\u001a\u00020\u0006H\u00c6\u0003J\t\u0010A\u001a\u00020\u0006H\u00c6\u0003J\u00be\u0001\u0010B\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\rH\u00c6\u0001\u00a2\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020\r2\b\u0010E\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010F\u001a\u00020GH\u00d6\u0001J\t\u0010H\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010#\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001eR\u0011\u0010\u0018\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u001eR\u0011\u0010\u0017\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u001eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010(R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0011\u0010\u0011\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010(\u00a8\u0006I"}, d2 = {"Lcom/example/todo/feature/todo/presentation/TodoState;", "", "items", "", "Lcom/example/todo/domain/model/Todo;", "title", "", "memo", "priority", "Lcom/example/todo/domain/model/TodoPriority;", "dueDate", "Ljava/time/LocalDateTime;", "isAlarmEnabled", "", "alarmTime", "originalTitle", "originalMemo", "originalPriority", "originalDueDate", "originalIsAlarmEnabled", "originalAlarmTime", "editingTodoId", "", "isSaving", "isLoadingEditor", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/example/todo/domain/model/TodoPriority;Ljava/time/LocalDateTime;ZLjava/time/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Lcom/example/todo/domain/model/TodoPriority;Ljava/time/LocalDateTime;ZLjava/time/LocalDateTime;Ljava/lang/Long;ZZ)V", "getAlarmTime", "()Ljava/time/LocalDateTime;", "canSave", "getCanSave", "()Z", "getDueDate", "getEditingTodoId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "hasUnsavedChanges", "getHasUnsavedChanges", "getItems", "()Ljava/util/List;", "getMemo", "()Ljava/lang/String;", "getOriginalAlarmTime", "getOriginalDueDate", "getOriginalIsAlarmEnabled", "getOriginalMemo", "getOriginalPriority", "()Lcom/example/todo/domain/model/TodoPriority;", "getOriginalTitle", "getPriority", "getTitle", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/example/todo/domain/model/TodoPriority;Ljava/time/LocalDateTime;ZLjava/time/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Lcom/example/todo/domain/model/TodoPriority;Ljava/time/LocalDateTime;ZLjava/time/LocalDateTime;Ljava/lang/Long;ZZ)Lcom/example/todo/feature/todo/presentation/TodoState;", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class TodoState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.example.todo.domain.model.Todo> items = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String title = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String memo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.todo.domain.model.TodoPriority priority = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime dueDate = null;
    private final boolean isAlarmEnabled = false;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime alarmTime = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String originalTitle = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String originalMemo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.todo.domain.model.TodoPriority originalPriority = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime originalDueDate = null;
    private final boolean originalIsAlarmEnabled = false;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDateTime originalAlarmTime = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long editingTodoId = null;
    private final boolean isSaving = false;
    private final boolean isLoadingEditor = false;
    
    public TodoState(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.todo.domain.model.Todo> items, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String memo, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.model.TodoPriority priority, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime dueDate, boolean isAlarmEnabled, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime alarmTime, @org.jetbrains.annotations.NotNull()
    java.lang.String originalTitle, @org.jetbrains.annotations.NotNull()
    java.lang.String originalMemo, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.model.TodoPriority originalPriority, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime originalDueDate, boolean originalIsAlarmEnabled, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime originalAlarmTime, @org.jetbrains.annotations.Nullable()
    java.lang.Long editingTodoId, boolean isSaving, boolean isLoadingEditor) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.todo.domain.model.Todo> getItems() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMemo() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.todo.domain.model.TodoPriority getPriority() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getDueDate() {
        return null;
    }
    
    public final boolean isAlarmEnabled() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getAlarmTime() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getOriginalTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getOriginalMemo() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.todo.domain.model.TodoPriority getOriginalPriority() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getOriginalDueDate() {
        return null;
    }
    
    public final boolean getOriginalIsAlarmEnabled() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime getOriginalAlarmTime() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getEditingTodoId() {
        return null;
    }
    
    public final boolean isSaving() {
        return false;
    }
    
    public final boolean isLoadingEditor() {
        return false;
    }
    
    public final boolean getCanSave() {
        return false;
    }
    
    public final boolean getHasUnsavedChanges() {
        return false;
    }
    
    public TodoState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.todo.domain.model.Todo> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.todo.domain.model.TodoPriority component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component11() {
        return null;
    }
    
    public final boolean component12() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component14() {
        return null;
    }
    
    public final boolean component15() {
        return false;
    }
    
    public final boolean component16() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.todo.domain.model.TodoPriority component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component5() {
        return null;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.todo.feature.todo.presentation.TodoState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.todo.domain.model.Todo> items, @org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String memo, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.model.TodoPriority priority, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime dueDate, boolean isAlarmEnabled, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime alarmTime, @org.jetbrains.annotations.NotNull()
    java.lang.String originalTitle, @org.jetbrains.annotations.NotNull()
    java.lang.String originalMemo, @org.jetbrains.annotations.NotNull()
    com.example.todo.domain.model.TodoPriority originalPriority, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime originalDueDate, boolean originalIsAlarmEnabled, @org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime originalAlarmTime, @org.jetbrains.annotations.Nullable()
    java.lang.Long editingTodoId, boolean isSaving, boolean isLoadingEditor) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}