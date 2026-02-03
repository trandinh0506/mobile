package com.example.uth_smarttasks.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskListScreen(
    viewModel: TaskListViewModel,
    onClick: (Int) -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.loadTasks()
    }

    val tasks by viewModel.tasks

    if (tasks.isEmpty()) {
        Text("No Tasks Yet")
    } else {
        LazyColumn {
            items(tasks) { task ->
                Text(
                    text = task.title,
                    modifier = Modifier
                        .clickable {
                            onClick(task.id)
                        }
                        .padding(16.dp)
                )
            }
        }
    }
}
