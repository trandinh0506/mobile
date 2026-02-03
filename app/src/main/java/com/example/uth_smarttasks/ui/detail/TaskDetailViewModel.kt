package com.example.uth_smarttasks.ui.detail

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uth_smarttasks.data.repository.TaskRepository
import com.example.uth_smarttasks.model.TaskDetail
import androidx.compose.runtime.State
import kotlinx.coroutines.launch

sealed class TaskDetailUiState {
    object Loading : TaskDetailUiState()
    data class Success(val task: TaskDetail) : TaskDetailUiState()
    data class Error(val message: String) : TaskDetailUiState()
}

class TaskDetailViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val _uiState =
        mutableStateOf<TaskDetailUiState>(TaskDetailUiState.Loading)
    val uiState: State<TaskDetailUiState> = _uiState

    fun loadTask(id: Int) {
        viewModelScope.launch {
            _uiState.value = TaskDetailUiState.Loading

            try {
                val response = repository.getTaskDetail(id)

                if (response.isSuccess && response.data != null) {
                    _uiState.value =
                        TaskDetailUiState.Success(task = response.data)
                } else {
                    _uiState.value =
                        TaskDetailUiState.Error(
                            message = response.message ?: "Unable to locate the task"
                        )
                }

            } catch (e: Exception) {
                _uiState.value =
                    TaskDetailUiState.Error(
                        message = e.message ?: "Unknown error"
                    )
            }
        }
    }

}
