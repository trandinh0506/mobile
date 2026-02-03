package com.example.uth_smarttasks.ui.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.uth_smarttasks.model.Subtask

@Composable
fun TaskDetailScreen(
    taskId: Int,
    viewModel: TaskDetailViewModel,
    navController: NavHostController
) {
    val uiState by viewModel.uiState

    LaunchedEffect(taskId) {
        viewModel.loadTask(taskId)
    }

    when (uiState) {
        is TaskDetailUiState.Loading -> {
            Text("Loading...")
        }

        is TaskDetailUiState.Success -> {
            val task = (uiState as TaskDetailUiState.Success).task
            Column {
                Text(text = task.title)
                Text(text = task.description ?: "")
            }
        }

        is TaskDetailUiState.Error -> {
            val message = (uiState as TaskDetailUiState.Error).message
            Column {
                Text(text = message)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Quay lại",
                    modifier = Modifier.clickable {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@Composable
fun SubtaskItem(subtask: Subtask) {
    Text(
        text = "- ${subtask.title} (${if (subtask.isCompleted) "Done" else "Pending"})",
        modifier = Modifier.padding(vertical = 4.dp)
    )
}
