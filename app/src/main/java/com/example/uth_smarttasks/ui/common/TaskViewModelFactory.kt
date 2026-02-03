package com.example.uth_smarttasks.ui.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.uth_smarttasks.data.repository.TaskRepository
import com.example.uth_smarttasks.ui.detail.TaskDetailViewModel
import com.example.uth_smarttasks.ui.list.TaskListViewModel

class TaskListViewModelFactory(
    private val repository: TaskRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(TaskListViewModel::class.java) ->
                TaskListViewModel(repository) as T

            modelClass.isAssignableFrom(TaskDetailViewModel::class.java) ->
                TaskDetailViewModel(repository) as T

            else -> throw IllegalArgumentException("Unknown ViewModel")
        }
    }
}
