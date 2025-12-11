package com.fathir.prak8.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.core.graphics.toColorInt
import com.fathir.prak8.databinding.ItemTodoBinding
import com.fathir.prak8.model.Todo

class TodoAdapter(
    private val todos: MutableList<Todo>,
    private val onCheckChanged: (Todo, Boolean) -> Unit,
    private val onDeleteClick: (Todo) -> Unit,
    private val onItemClick: (Todo) -> Unit
) : RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    inner class TodoViewHolder(private val binding: ItemTodoBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(todo: Todo) {

            binding.cbCompleted.setOnCheckedChangeListener(null)

            binding.cbCompleted.isChecked = todo.completed
            binding.tvTitle.text = todo.title
            binding.tvDescription.text = todo.description
            binding.tvDeadline.text = todo.deadline


            if (todo.completed) {
                binding.root.setCardBackgroundColor("#E0E0E0".toColorInt())
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                binding.tvTitle.setTextColor("#9E9E9E".toColorInt())
                binding.tvDescription.setTextColor("#BDBDBD".toColorInt())
            } else {
                binding.root.setCardBackgroundColor("#F5F5F5".toColorInt())
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                binding.tvTitle.setTextColor("#1A1A1A".toColorInt())
                binding.tvDescription.setTextColor("#666666".toColorInt())
            }

            binding.cbCompleted.setOnCheckedChangeListener { _, isChecked ->
                onCheckChanged(todo, isChecked)
            }

            binding.btnDelete.setOnClickListener {
                onDeleteClick(todo)
            }

            binding.root.setOnClickListener {
                onItemClick(todo)
            }
        }
    }

    fun updateData(newTodos: List<Todo>) {
        todos.clear()
        todos.addAll(newTodos)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        holder.bind(todos[position])
    }

    override fun getItemCount() = todos.size
}
