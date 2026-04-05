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
public final class GetTodosUseCase_Factory implements Factory<GetTodosUseCase> {
  private final Provider<TodoRepository> repositoryProvider;

  public GetTodosUseCase_Factory(Provider<TodoRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetTodosUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetTodosUseCase_Factory create(Provider<TodoRepository> repositoryProvider) {
    return new GetTodosUseCase_Factory(repositoryProvider);
  }

  public static GetTodosUseCase newInstance(TodoRepository repository) {
    return new GetTodosUseCase(repository);
  }
}
