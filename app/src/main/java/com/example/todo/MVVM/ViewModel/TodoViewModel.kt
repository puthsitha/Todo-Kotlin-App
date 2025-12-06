package com.example.todo.MVVM.ViewModel

import com.example.todo.MVVM.Todo
import com.example.todo.MVVM.TodoRepository

class TodoViewModel(private val repository: TodoRepository = TodoRepository()) {

    private val _todos = mutableListOf<Todo>()
    val todos: List<Todo> get() = _todos.toList()

    private var onTodosChanged: ((List<Todo>) -> Unit)? = null
    private var onError: ((String) -> Unit)? = null
    private var onSuccess: ((String) -> Unit)? = null

    fun observeTodos(callback: (List<Todo>) -> Unit) {
        onTodosChanged = callback
        loadTodos()
    }

    fun observeErrors(callback: (String) -> Unit) {
        onError = callback
    }

    fun observeSuccess(callback: (String) -> Unit) {
        onSuccess = callback
    }

    fun loadTodos() {
        _todos.clear()
        _todos.addAll(repository.getAll())
        onTodosChanged?.invoke(todos)
    }

    fun addTodo(title: String, description: String) {
        if (title.isBlank()) {
            onError?.invoke("Title cannot be empty")
            return
        }

        repository.create(Todo(title = title, description = description))
        onSuccess?.invoke("Todo added successfully")
        loadTodos()
    }

    fun updateTodo(todo: Todo) {
        val success = repository.update(todo)
        if (success) {
            onSuccess?.invoke("Todo updated")
            loadTodos()
        } else {
            onError?.invoke("Failed to update todo")
        }
    }

    fun deleteTodo(id: Int) {
        val success = repository.delete(id)
        if (success) {
            onSuccess?.invoke("Todo deleted")
            loadTodos()
        } else {
            onError?.invoke("Failed to delete todo")
        }
    }

    fun toggleTodo(id: Int) {
        repository.toggleComplete(id)
        loadTodos()
    }
}