package com.example.todo.MVP.View

import com.example.todo.MVP.Todo

interface TodoView {
    fun showTodos(todos: List<Todo>)
    fun showLoading()
    fun hideLoading()
    fun showError(message: String)
    fun showSuccess(message: String)
    fun clearInputs()
}
