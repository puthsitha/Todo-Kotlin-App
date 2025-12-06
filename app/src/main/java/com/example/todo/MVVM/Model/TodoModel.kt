package com.example.todo.MVVM.Model

import com.example.todo.MVVM.Todo
import com.example.todo.MVVM.TodoRepository

class TodoModel {
    private val repository = TodoRepository()

    fun getAllTodos() = repository.getAll()
    fun createTodo(title: String, desc: String) = repository.create(Todo(title = title, description = desc))
    fun updateTodo(todo: Todo) = repository.update(todo)
    fun deleteTodo(id: Int) = repository.delete(id)
    fun toggleTodo(id: Int) = repository.toggleComplete(id)
}