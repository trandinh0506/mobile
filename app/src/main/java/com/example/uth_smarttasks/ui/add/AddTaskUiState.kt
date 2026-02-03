package com.example.uth_smarttasks.ui.add

sealed class AddTaskUiState {
    object Idle : AddTaskUiState()
    object Loading : AddTaskUiState()
    object Success : AddTaskUiState()
    data class Error(val message: String) : AddTaskUiState()
}
