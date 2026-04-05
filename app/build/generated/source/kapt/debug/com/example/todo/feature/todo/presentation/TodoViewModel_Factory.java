package com.example.todo.feature.todo.presentation;

import androidx.lifecycle.SavedStateHandle;
import com.example.todo.alarm.TodoAlarmScheduler;
import com.example.todo.domain.usecase.AddTodoUseCase;
import com.example.todo.domain.usecase.DeleteTodoUseCase;
import com.example.todo.domain.usecase.GetTodoByIdUseCase;
import com.example.todo.domain.usecase.GetTodosUseCase;
import com.example.todo.domain.usecase.ToggleTodoCompleteUseCase;
import com.example.todo.domain.usecase.UpdateTodoUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class TodoViewModel_Factory implements Factory<TodoViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<GetTodosUseCase> getTodosUseCaseProvider;

  private final Provider<GetTodoByIdUseCase> getTodoByIdUseCaseProvider;

  private final Provider<AddTodoUseCase> addTodoUseCaseProvider;

  private final Provider<UpdateTodoUseCase> updateTodoUseCaseProvider;

  private final Provider<DeleteTodoUseCase> deleteTodoUseCaseProvider;

  private final Provider<ToggleTodoCompleteUseCase> toggleTodoCompleteUseCaseProvider;

  private final Provider<TodoAlarmScheduler> alarmSchedulerProvider;

  public TodoViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetTodosUseCase> getTodosUseCaseProvider,
      Provider<GetTodoByIdUseCase> getTodoByIdUseCaseProvider,
      Provider<AddTodoUseCase> addTodoUseCaseProvider,
      Provider<UpdateTodoUseCase> updateTodoUseCaseProvider,
      Provider<DeleteTodoUseCase> deleteTodoUseCaseProvider,
      Provider<ToggleTodoCompleteUseCase> toggleTodoCompleteUseCaseProvider,
      Provider<TodoAlarmScheduler> alarmSchedulerProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.getTodosUseCaseProvider = getTodosUseCaseProvider;
    this.getTodoByIdUseCaseProvider = getTodoByIdUseCaseProvider;
    this.addTodoUseCaseProvider = addTodoUseCaseProvider;
    this.updateTodoUseCaseProvider = updateTodoUseCaseProvider;
    this.deleteTodoUseCaseProvider = deleteTodoUseCaseProvider;
    this.toggleTodoCompleteUseCaseProvider = toggleTodoCompleteUseCaseProvider;
    this.alarmSchedulerProvider = alarmSchedulerProvider;
  }

  @Override
  public TodoViewModel get() {
    return newInstance(savedStateHandleProvider.get(), getTodosUseCaseProvider.get(), getTodoByIdUseCaseProvider.get(), addTodoUseCaseProvider.get(), updateTodoUseCaseProvider.get(), deleteTodoUseCaseProvider.get(), toggleTodoCompleteUseCaseProvider.get(), alarmSchedulerProvider.get());
  }

  public static TodoViewModel_Factory create(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetTodosUseCase> getTodosUseCaseProvider,
      Provider<GetTodoByIdUseCase> getTodoByIdUseCaseProvider,
      Provider<AddTodoUseCase> addTodoUseCaseProvider,
      Provider<UpdateTodoUseCase> updateTodoUseCaseProvider,
      Provider<DeleteTodoUseCase> deleteTodoUseCaseProvider,
      Provider<ToggleTodoCompleteUseCase> toggleTodoCompleteUseCaseProvider,
      Provider<TodoAlarmScheduler> alarmSchedulerProvider) {
    return new TodoViewModel_Factory(savedStateHandleProvider, getTodosUseCaseProvider, getTodoByIdUseCaseProvider, addTodoUseCaseProvider, updateTodoUseCaseProvider, deleteTodoUseCaseProvider, toggleTodoCompleteUseCaseProvider, alarmSchedulerProvider);
  }

  public static TodoViewModel newInstance(SavedStateHandle savedStateHandle,
      GetTodosUseCase getTodosUseCase, GetTodoByIdUseCase getTodoByIdUseCase,
      AddTodoUseCase addTodoUseCase, UpdateTodoUseCase updateTodoUseCase,
      DeleteTodoUseCase deleteTodoUseCase, ToggleTodoCompleteUseCase toggleTodoCompleteUseCase,
      TodoAlarmScheduler alarmScheduler) {
    return new TodoViewModel(savedStateHandle, getTodosUseCase, getTodoByIdUseCase, addTodoUseCase, updateTodoUseCase, deleteTodoUseCase, toggleTodoCompleteUseCase, alarmScheduler);
  }
}
