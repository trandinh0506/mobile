package com.example.uth_smarttasks.ui.list

import androidx.lifecycle.ViewModel
import com.example.uth_smarttasks.data.repository.TaskRepository
import com.example.uth_smarttasks.model.Task
import kotlin.collections.emptyList
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TaskListViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val _tasks = mutableStateOf<List<Task>>(emptyList())
    val tasks: State<List<Task>> = _tasks

    fun loadTasks() {
        viewModelScope.launch {
            _tasks.value = repository.getTasks()
        }
    }
}
