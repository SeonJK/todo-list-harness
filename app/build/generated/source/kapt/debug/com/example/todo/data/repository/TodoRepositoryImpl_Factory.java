package com.example.todo.data.repository;

import com.example.todo.data.local.TodoDao;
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
public final class TodoRepositoryImpl_Factory implements Factory<TodoRepositoryImpl> {
  private final Provider<TodoDao> todoDaoProvider;

  public TodoRepositoryImpl_Factory(Provider<TodoDao> todoDaoProvider) {
    this.todoDaoProvider = todoDaoProvider;
  }

  @Override
  public TodoRepositoryImpl get() {
    return newInstance(todoDaoProvider.get());
  }

  public static TodoRepositoryImpl_Factory create(Provider<TodoDao> todoDaoProvider) {
    return new TodoRepositoryImpl_Factory(todoDaoProvider);
  }

  public static TodoRepositoryImpl newInstance(TodoDao todoDao) {
    return new TodoRepositoryImpl(todoDao);
  }
}
