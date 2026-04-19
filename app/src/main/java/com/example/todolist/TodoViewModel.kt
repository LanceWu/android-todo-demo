package com.example.todolist

import androidx.lifecycle.*
import kotlinx.coroutines.launch

class TodoViewModel(private val todoDao: TodoDao) : ViewModel() {

    val allTodos: LiveData<List<Todo>> = todoDao.getAll().asLiveData()

    fun insert(todo: Todo) = viewModelScope.launch {
        todoDao.insert(todo)
    }

    fun update(todo: Todo) = viewModelScope.launch {
        todoDao.update(todo)
    }

    fun delete(todo: Todo) = viewModelScope.launch {
        todoDao.delete(todo)
    }

    fun deleteDone() = viewModelScope.launch {
        todoDao.deleteDone()
    }
}

class TodoViewModelFactory(private val todoDao: TodoDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TodoViewModel(todoDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
