package com.jintu.todo_app.domain.repository
import com.jintu.todo_app.domain.model.Todo
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    suspend fun addTodo(todo: Todo)
    suspend fun deleteTodo(todo: Todo)
    fun getTodos(): Flow<List<Todo>>
}