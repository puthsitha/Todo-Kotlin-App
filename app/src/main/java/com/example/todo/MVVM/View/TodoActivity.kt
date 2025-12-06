package com.example.todo.MVVM.View

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText
import com.example.todo.MVVM.Todo
import com.example.todo.MVVM.TodoAdapter
import com.example.todo.MVVM.ViewModel.TodoViewModel
import com.example.todo.R

class TodoActivityMVVM : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TodoAdapter
    private lateinit var fab: FloatingActionButton
    private lateinit var emptyView: TextView

    private val viewModel = TodoViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_todo)

        title = "Todo App - MVVM"

        setupViews()
        observeViewModel()
        viewModel.loadTodos()
    }

    private fun setupViews() {
        recyclerView = findViewById(R.id.recyclerView)
        fab = findViewById(R.id.fab)
        emptyView = findViewById(R.id.emptyView)

        adapter = TodoAdapter(
            onToggle = { todo -> viewModel.toggleTodo(todo.id) },
            onDelete = { todo -> showDeleteConfirmation(todo.id) },
            onEdit = { todo -> showEditDialog(todo) }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        fab.setOnClickListener { showAddDialog() }
    }

    private fun observeViewModel() {
        viewModel.observeTodos { todos ->
            adapter.submitList(todos)
            emptyView.visibility = if (todos.isEmpty()) View.VISIBLE else View.GONE
            recyclerView.visibility = if (todos.isEmpty()) View.GONE else View.VISIBLE
        }

        viewModel.observeErrors { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }

        viewModel.observeSuccess { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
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
                viewModel.addTodo(title, desc)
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
                viewModel.updateTodo(todo.copy(title = title, description = desc))
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteConfirmation(id: Int) {
        AlertDialog.Builder(this)
            .setTitle("Delete Todo")
            .setMessage("Are you sure you want to delete this todo?")
            .setPositiveButton("Delete") { _, _ -> viewModel.deleteTodo(id) }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
