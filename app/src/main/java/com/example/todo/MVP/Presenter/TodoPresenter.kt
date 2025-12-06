package com.example.todo.MVP.Presenter

import com.example.todo.MVP.Todo
import com.example.todo.MVP.TodoRepository
import com.example.todo.MVP.View.TodoView

class TodoPresenter(
    private var view: TodoView?,
    private val repository: TodoRepository = TodoRepository()
) {

    fun loadTodos() {
        view?.showLoading()
        val todos = repository.getAll()
        view?.hideLoading()
        view?.showTodos(todos)
    }

    fun addTodo(title: String, description: String) {
        if (title.isBlank()) {
            view?.showError("Title is required")
            return
        }

        view?.showLoading()
        repository.create(Todo(title = title, description = description))
        view?.hideLoading()
        view?.showSuccess("Todo created successfully")
        view?.clearInputs()
        loadTodos()
    }

    fun updateTodo(todo: Todo) {
        view?.showLoading()
        val success = repository.update(todo)
        view?.hideLoading()

        if (success) {
            view?.showSuccess("Todo updated")
            loadTodos()
        } else {
            view?.showError("Failed to update todo")
        }
    }

    fun deleteTodo(id: Int) {
        view?.showLoading()
        val success = repository.delete(id)
        view?.hideLoading()

        if (success) {
            view?.showSuccess("Todo deleted")
            loadTodos()
        } else {
            view?.showError("Failed to delete todo")
        }
    }

    fun toggleTodo(id: Int) {
        repository.toggleComplete(id)
        loadTodos()
    }

    fun onDestroy() {
        view = null
    }
}