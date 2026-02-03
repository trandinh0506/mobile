package com.example.uth_smarttasks.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uth_smarttasks.data.repository.TaskRepository
import com.example.uth_smarttasks.model.Task
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State

class AddTaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val _uiState =
        mutableStateOf<AddTaskUiState>(AddTaskUiState.Idle)
    val uiState: State<AddTaskUiState> = _uiState

    fun addTask(title: String, description: String) {
        if (title.isBlank()) {
            _uiState.value =
                AddTaskUiState.Error("Task title cannot be empty")
            return
        }

        viewModelScope.launch {
            _uiState.value = AddTaskUiState.Loading
            try {
                repository.addTask(
                    Task(
                        id = 0,
                        title = title,
                        description = description
                    )
                )
                _uiState.value = AddTaskUiState.Success
            } catch (e: Exception) {
                _uiState.value =
                    AddTaskUiState.Error(
                        e.message ?: "Failed to add task"
                    )
            }
        }
    }

    fun resetState() {
        _uiState.value = AddTaskUiState.Idle
    }
}
