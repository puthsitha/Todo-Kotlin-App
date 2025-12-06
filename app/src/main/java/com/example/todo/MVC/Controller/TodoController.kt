import com.example.todo.MVC.Model.TodoModel
import com.example.todo.MVC.Todo
import com.example.todo.MVC.View.TodoView

class TodoController(private val model: TodoModel) {
    private var view: TodoView? = null

    fun attachView(v: TodoView) {
        view = v
        refreshView()
    }

    fun detachView() {
        view = null
    }

    fun loadTodos() {
        refreshView()
    }

    fun addTodo(title: String, desc: String) {
        if (title.isBlank()) {
            view?.showError("Title cannot be empty")
            return
        }
        model.createTodo(title, desc)
        refreshView()
        view?.showSuccess("Todo added")
    }

    fun updateTodo(todo: Todo) {
        model.updateTodo(todo)
        refreshView()
        view?.showSuccess("Todo updated")
    }

    fun deleteTodo(id: Int) {
        model.deleteTodo(id)
        refreshView()
        view?.showSuccess("Todo deleted")
    }

    fun toggleTodo(id: Int) {
        model.toggleTodo(id)
        refreshView()
    }

    private fun refreshView() {
        view?.displayTodos(model.getAllTodos())
    }
}