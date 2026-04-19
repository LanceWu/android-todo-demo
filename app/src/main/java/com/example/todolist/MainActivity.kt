package com.example.todolist

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todolist.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TodoViewModel by viewModels {
        TodoViewModelFactory((application as TodoApplication).database.todoDao())
    }
    private lateinit var adapter: TodoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TodoAdapter(
            onCheckChanged = { todo -> viewModel.update(todo) },
            onDelete = { todo -> viewModel.delete(todo) }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // 添加输入
        binding.editText.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val text = binding.editText.text.toString().trim()
                if (text.isNotEmpty()) {
                    viewModel.insert(Todo(content = text))
                    binding.editText.text?.clear()
                }
                true
            } else false
        }

        binding.buttonAdd.setOnClickListener {
            val text = binding.editText.text.toString().trim()
            if (text.isNotEmpty()) {
                viewModel.insert(Todo(content = text))
                binding.editText.text?.clear()
            }
        }

        // 清除已完成
        binding.buttonClearDone.setOnClickListener {
            viewModel.deleteDone()
        }

        // 观察数据
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allTodos.collect { todos ->
                    adapter.submitList(todos)
                    binding.buttonClearDone.isEnabled = todos.any { it.isDone }
                }
            }
        }
    }
}
