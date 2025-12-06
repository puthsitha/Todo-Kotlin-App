package com.example.todo.MVC.Model

import com.example.todo.MVC.Todo
import com.example.todo.MVC.TodoRepository

class TodoModel {
    private val repository = TodoRepository()

    fun getAllTodos() = repository.getAll()
    fun createTodo(title: String, desc: String) = repository.create(Todo(title = title, description = desc))
    fun updateTodo(todo: Todo) = repository.update(todo)
    fun deleteTodo(id: Int) = repository.delete(id)
    fun toggleTodo(id: Int) = repository.toggleComplete(id)
}