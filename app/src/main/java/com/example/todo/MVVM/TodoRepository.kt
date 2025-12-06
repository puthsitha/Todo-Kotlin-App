package com.example.todo.MVVM

class TodoRepository {
    private val todos = mutableListOf<Todo>()
    private var nextId = 1

    init {
        // Add sample data
        create(Todo(title = "Sample com.example.todo.MVC.Todo", description = "This is a sample todo item"))
    }

    fun getAll(): List<Todo> = todos.toList()

    fun getById(id: Int): Todo? = todos.find { it.id == id }

    fun create(todo: Todo): Todo {
        val newTodo = todo.copy(id = nextId++)
        todos.add(newTodo)
        return newTodo
    }

    fun update(todo: Todo): Boolean {
        val index = todos.indexOfFirst { it.id == todo.id }
        return if (index != -1) {
            todos[index] = todo
            true
        } else false
    }

    fun delete(id: Int): Boolean = todos.removeIf { it.id == id }

    fun toggleComplete(id: Int): Boolean {
        val todo = getById(id)
        return if (todo != null) {
            update(todo.copy(isCompleted = !todo.isCompleted))
        } else false
    }
}