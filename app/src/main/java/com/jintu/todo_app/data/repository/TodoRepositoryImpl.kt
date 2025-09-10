package com.jintu.todo_app.data.repository
import com.jintu.todo_app.data.local.TodoDao
import com.jintu.todo_app.data.local.toTodo
import com.jintu.todo_app.data.local.toTodoEntity
import com.jintu.todo_app.domain.model.Todo
import com.jintu.todo_app.domain.repository.TodoRepository



import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TodoRepositoryImpl @Inject constructor(
    private val todoDao: TodoDao
) : TodoRepository {
    override suspend fun addTodo(todo: Todo) {
        todoDao.addTodo(todo.toTodoEntity())
    }

    override suspend fun deleteTodo(todo: Todo) {
        todoDao.deleteTodo(todo.toTodoEntity())
    }

    override fun getTodos(): Flow<List<Todo>> {
        return todoDao.getTodos().map { todoEntities ->
            todoEntities.map { it.toTodo() }
        }
    }
}