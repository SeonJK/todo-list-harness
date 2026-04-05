package com.example.todo.domain.usecase;

import com.example.todo.domain.repository.TodoRepository;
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
public final class UpdateTodoUseCase_Factory implements Factory<UpdateTodoUseCase> {
  private final Provider<TodoRepository> repositoryProvider;

  public UpdateTodoUseCase_Factory(Provider<TodoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public UpdateTodoUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static UpdateTodoUseCase_Factory create(Provider<TodoRepository> repositoryProvider) {
    return new UpdateTodoUseCase_Factory(repositoryProvider);
  }

  public static UpdateTodoUseCase newInstance(TodoRepository repository) {
    return new UpdateTodoUseCase(repository);
  }
}
