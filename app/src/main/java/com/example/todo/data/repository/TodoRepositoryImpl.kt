package com.example.todo.data.repository

import com.example.todo.data.local.TodoDao
import com.example.todo.data.local.toDomain
import com.example.todo.data.local.toEntity
import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.TodoRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl @Inject constructor(
    private val todoDao: TodoDao
) : TodoRepository {
    override fun getTodos(): Flow<List<Todo>> = todoDao.getTodos().map { entities ->
        entities.map { it.toDomain() }
    }

    override suspend fun getTodoById(id: Long): Todo? = todoDao.getTodoById(id)?.toDomain()

    override suspend fun insertTodo(todo: Todo): Long = todoDao.insertTodo(todo.toEntity())

    override suspend fun updateTodo(todo: Todo) {
        todoDao.updateTodo(todo.toEntity())
    }

    override suspend fun deleteTodo(todo: Todo) {
        todoDao.deleteTodo(todo.toEntity())
    }
}
