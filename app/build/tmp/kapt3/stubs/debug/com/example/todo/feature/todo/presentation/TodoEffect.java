package com.example.todo.feature.todo.presentation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t\u00a8\u0006\n"}, d2 = {"Lcom/example/todo/feature/todo/presentation/TodoEffect;", "", "NavigateBack", "NavigateToAdd", "NavigateToEdit", "ShowMessage", "Lcom/example/todo/feature/todo/presentation/TodoEffect$NavigateBack;", "Lcom/example/todo/feature/todo/presentation/TodoEffect$NavigateToAdd;", "Lcom/example/todo/feature/todo/presentation/TodoEffect$NavigateToEdit;", "Lcom/example/todo/feature/todo/presentation/TodoEffect$ShowMessage;", "app_debug"})
public abstract interface TodoEffect {
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/example/todo/feature/todo/presentation/TodoEffect$NavigateBack;", "Lcom/example/todo/feature/todo/presentation/TodoEffect;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class NavigateBack implements com.example.todo.feature.todo.presentation.TodoEffect {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.todo.feature.todo.presentation.TodoEffect.NavigateBack INSTANCE = null;
        
        private NavigateBack() {
            super();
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/example/todo/feature/todo/presentation/TodoEffect$NavigateToAdd;", "Lcom/example/todo/feature/todo/presentation/TodoEffect;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class NavigateToAdd implements com.example.todo.feature.todo.presentation.TodoEffect {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.todo.feature.todo.presentation.TodoEffect.NavigateToAdd INSTANCE = null;
        
        private NavigateToAdd() {
            super();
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/example/todo/feature/todo/presentation/TodoEffect$NavigateToEdit;", "Lcom/example/todo/feature/todo/presentation/TodoEffect;", "todoId", "", "(J)V", "getTodoId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class NavigateToEdit implements com.example.todo.feature.todo.presentation.TodoEffect {
        private final long todoId = 0L;
        
        public NavigateToEdit(long todoId) {
            super();
        }
        
        public final long getTodoId() {
            return 0L;
        }
        
        public final long component1() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.todo.feature.todo.presentation.TodoEffect.NavigateToEdit copy(long todoId) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a"}, d2 = {"Lcom/example/todo/feature/todo/presentation/TodoEffect$ShowMessage;", "Lcom/example/todo/feature/todo/presentation/TodoEffect;", "message", "Lcom/example/todo/feature/todo/presentation/UiMessage;", "actionLabel", "Lcom/example/todo/feature/todo/presentation/UiText;", "actionId", "", "(Lcom/example/todo/feature/todo/presentation/UiMessage;Lcom/example/todo/feature/todo/presentation/UiText;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getActionLabel", "()Lcom/example/todo/feature/todo/presentation/UiText;", "getMessage", "()Lcom/example/todo/feature/todo/presentation/UiMessage;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class ShowMessage implements com.example.todo.feature.todo.presentation.TodoEffect {
        @org.jetbrains.annotations.NotNull()
        private final com.example.todo.feature.todo.presentation.UiMessage message = null;
        @org.jetbrains.annotations.Nullable()
        private final com.example.todo.feature.todo.presentation.UiText actionLabel = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String actionId = null;
        
        public ShowMessage(@org.jetbrains.annotations.NotNull()
        com.example.todo.feature.todo.presentation.UiMessage message, @org.jetbrains.annotations.Nullable()
        com.example.todo.feature.todo.presentation.UiText actionLabel, @org.jetbrains.annotations.Nullable()
        java.lang.String actionId) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.todo.feature.todo.presentation.UiMessage getMessage() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.example.todo.feature.todo.presentation.UiText getActionLabel() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getActionId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.todo.feature.todo.presentation.UiMessage component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.example.todo.feature.todo.presentation.UiText component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.todo.feature.todo.presentation.TodoEffect.ShowMessage copy(@org.jetbrains.annotations.NotNull()
        com.example.todo.feature.todo.presentation.UiMessage message, @org.jetbrains.annotations.Nullable()
        com.example.todo.feature.todo.presentation.UiText actionLabel, @org.jetbrains.annotations.Nullable()
        java.lang.String actionId) {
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
}