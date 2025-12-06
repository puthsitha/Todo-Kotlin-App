package com.example.todo.MVP.View

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText
import com.example.todo.MVP.Todo
import com.example.todo.MVP.TodoAdapter
import com.example.todo.MVP.Presenter.TodoPresenter
import com.example.todo.R

class TodoActivityMVP : AppCompatActivity(), TodoView {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TodoAdapter
    private lateinit var fab: FloatingActionButton
    private lateinit var emptyView: TextView
    private lateinit var progressBar: ProgressBar

    private lateinit var presenter: TodoPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_todo)

        title = "Todo App - MVP"

        setupViews()
        presenter = TodoPresenter(this)
        presenter.loadTodos()
    }

    private fun setupViews() {
        recyclerView = findViewById(R.id.recyclerView)
        fab = findViewById(R.id.fab)
        emptyView = findViewById(R.id.emptyView)
        progressBar = findViewById(R.id.progressBar)

        adapter = TodoAdapter(
            onToggle = { todo -> presenter.toggleTodo(todo.id) },
            onDelete = { todo -> showDeleteConfirmation(todo.id) },
            onEdit = { todo -> showEditDialog(todo) }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        fab.setOnClickListener { showAddDialog() }
    }

    private fun showAddDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_todo, null)
        val titleInput = dialogView.findViewById<TextInputEditText>(R.id.titleInput)
        val descInput = dialogView.findViewById<TextInputEditText>(R.id.descriptionInput)

        AlertDialog.Builder(this)
            .setTitle("Add Todo")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val title = titleInput.text.toString()
                val desc = descInput.text.toString()
                presenter.addTodo(title, desc)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showEditDialog(todo: Todo) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_todo, null)
        val titleInput = dialogView.findViewById<TextInputEditText>(R.id.titleInput)
        val descInput = dialogView.findViewById<TextInputEditText>(R.id.descriptionInput)

        titleInput.setText(todo.title)
        descInput.setText(todo.description)

        AlertDialog.Builder(this)
            .setTitle("Edit Todo")
            .setView(dialogView)
            .setPositiveButton("Update") { _, _ ->
                val title = titleInput.text.toString()
                val desc = descInput.text.toString()
                presenter.updateTodo(todo.copy(title = title, description = desc))
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteConfirmation(id: Int) {
        AlertDialog.Builder(this)
            .setTitle("Delete Todo")
            .setMessage("Are you sure you want to delete this todo?")
            .setPositiveButton("Delete") { _, _ -> presenter.deleteTodo(id) }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun showTodos(todos: List<Todo>) {
        adapter.submitList(todos)
        emptyView.visibility = if (todos.isEmpty()) View.VISIBLE else View.GONE
        recyclerView.visibility = if (todos.isEmpty()) View.GONE else View.VISIBLE
    }

    override fun showLoading() {
        progressBar.visibility = View.VISIBLE
    }

    override fun hideLoading() {
        progressBar.visibility = View.GONE
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun showSuccess(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun clearInputs() {
        // Handled in dialog
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }
}