package com.jintu.todo_app.domain.usecase
import com.jintu.todo_app.domain.model.Todo
import com.jintu.todo_app.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTodos @Inject constructor(
    private val repository: TodoRepository
) {
    operator fun invoke(): Flow<List<Todo>> {
        return repository.getTodos()
    }
}