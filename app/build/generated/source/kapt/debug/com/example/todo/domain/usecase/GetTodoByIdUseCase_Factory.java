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
public final class GetTodoByIdUseCase_Factory implements Factory<GetTodoByIdUseCase> {
  private final Provider<TodoRepository> repositoryProvider;

  public GetTodoByIdUseCase_Factory(Provider<TodoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetTodoByIdUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetTodoByIdUseCase_Factory create(Provider<TodoRepository> repositoryProvider) {
    return new GetTodoByIdUseCase_Factory(repositoryProvider);
  }

  public static GetTodoByIdUseCase newInstance(TodoRepository repository) {
    return new GetTodoByIdUseCase(repository);
  }
}
