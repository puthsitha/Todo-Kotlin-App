package com.example.todo.MVC.View

import com.example.todo.MVC.Todo

interface TodoView {
    fun displayTodos(todos: List<Todo>)
    fun showError(message: String)
    fun showSuccess(message: String)
}