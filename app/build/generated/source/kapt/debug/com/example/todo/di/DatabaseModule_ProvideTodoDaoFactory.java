package com.example.todo.di;

import com.example.todo.data.local.AppDatabase;
import com.example.todo.data.local.TodoDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideTodoDaoFactory implements Factory<TodoDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideTodoDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public TodoDao get() {
    return provideTodoDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideTodoDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideTodoDaoFactory(databaseProvider);
  }

  public static TodoDao provideTodoDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideTodoDao(database));
  }
}
