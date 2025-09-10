package com.jintu.todo_app.data.local
import com.jintu.todo_app.domain.model.Todo


fun TodoEntity.toTodo(): Todo {
    return Todo(
        id = id,
        title = title,
        isDone = isDone
    )
}

fun Todo.toTodoEntity(): TodoEntity {
    return TodoEntity(
        id = id,
        title = title,
        isDone = isDone
    )
}