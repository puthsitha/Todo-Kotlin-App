package com.example.todo.MVVM

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.todo.R

class TodoAdapter(
    private val onToggle: (Todo) -> Unit,
    private val onDelete: (Todo) -> Unit,
    private val onEdit: (Todo) -> Unit
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    private var todos = listOf<Todo>()

    fun submitList(newTodos: List<Todo>) {
        todos = newTodos
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        holder.bind(todos[position])
    }

    override fun getItemCount() = todos.size

    inner class TodoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val checkBox: CheckBox = view.findViewById(R.id.todoCheckBox)
        private val titleText: TextView = view.findViewById(R.id.todoTitle)
        private val descText: TextView = view.findViewById(R.id.todoDescription)
        private val editBtn: ImageButton = view.findViewById(R.id.editButton)
        private val deleteBtn: ImageButton = view.findViewById(R.id.deleteButton)

        fun bind(todo: Todo) {
            checkBox.isChecked = todo.isCompleted
            titleText.text = todo.title
            descText.text = todo.description

            titleText.paintFlags = if (todo.isCompleted) {
                titleText.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                titleText.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            checkBox.setOnClickListener { onToggle(todo) }
            editBtn.setOnClickListener { onEdit(todo) }
            deleteBtn.setOnClickListener { onDelete(todo) }
        }
    }
}