package com.jintu.todo_app.presentation.todo_list
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jintu.todo_app.domain.model.Todo
import com.jintu.todo_app.domain.usecase.AddTodo
import com.jintu.todo_app.domain.usecase.DeleteTodo
import com.jintu.todo_app.domain.usecase.GetTodos
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class TodoListViewModel @Inject constructor(
    private val getTodos: GetTodos,
    private val addTodo: AddTodo,
    private val deleteTodo: DeleteTodo
) : ViewModel() {

    private val _todos = mutableStateOf<List<Todo>>(emptyList())
    val todos: State<List<Todo>> = _todos

    private val _newTodoText = mutableStateOf("")
    val newTodoText: State<String> = _newTodoText

    init {
        getTodos()
    }

    fun onNewTodoTextChange(text: String) {
        _newTodoText.value = text
    }

    fun onAddTodo() {
        if (_newTodoText.value.isNotBlank()) {
            val newTodo = Todo(id = 0, title = _newTodoText.value, isDone = false)
            viewModelScope.launch {
                addTodo(newTodo)
                _newTodoText.value = ""
            }
        }
    }

    fun onToggleTodoDone(todo: Todo) {
        viewModelScope.launch {
            val updatedTodo = todo.copy(isDone = !todo.isDone)
            addTodo(updatedTodo)
        }
    }

    fun onDeleteTodo(todo: Todo) {
        viewModelScope.launch {
            deleteTodo(todo)
        }
    }

    private fun getTodos() {
        getTodos.invoke().onEach { todos ->
            _todos.value = todos
        }.launchIn(viewModelScope)
    }
}