package com.example.todo.domain.usecase;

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
public final class ToggleTodoCompleteUseCase_Factory implements Factory<ToggleTodoCompleteUseCase> {
  private final Provider<UpdateTodoUseCase> updateTodoUseCaseProvider;

  public ToggleTodoCompleteUseCase_Factory(Provider<UpdateTodoUseCase> updateTodoUseCaseProvider) {
    this.updateTodoUseCaseProvider = updateTodoUseCaseProvider;
  }

  @Override
  public ToggleTodoCompleteUseCase get() {
    return newInstance(updateTodoUseCaseProvider.get());
  }

  public static ToggleTodoCompleteUseCase_Factory create(
      Provider<UpdateTodoUseCase> updateTodoUseCaseProvider) {
    return new ToggleTodoCompleteUseCase_Factory(updateTodoUseCaseProvider);
  }

  public static ToggleTodoCompleteUseCase newInstance(UpdateTodoUseCase updateTodoUseCase) {
    return new ToggleTodoCompleteUseCase(updateTodoUseCase);
  }
}
