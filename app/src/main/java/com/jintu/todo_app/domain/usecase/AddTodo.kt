package com.jintu.todo_app.domain.usecase
import com.jintu.todo_app.domain.model.Todo
import com.jintu.todo_app.domain.repository.TodoRepository
import javax.inject.Inject


class AddTodo @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(todo: Todo) {
        repository.addTodo(todo)
    }
}