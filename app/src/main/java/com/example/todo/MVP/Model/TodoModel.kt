package com.example.todo.MVP.Model

import com.example.todo.MVP.Todo
import com.example.todo.MVP.TodoRepository

class TodoModel {
    private val repository = TodoRepository()

    fun getAllTodos() = repository.getAll()
    fun createTodo(title: String, desc: String) = repository.create(Todo(title = title, description = desc))
    fun updateTodo(todo: Todo) = repository.update(todo)
    fun deleteTodo(id: Int) = repository.delete(id)
    fun toggleTodo(id: Int) = repository.toggleComplete(id)
}