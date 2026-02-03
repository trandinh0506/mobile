package com.example.uth_smarttasks.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.uth_smarttasks.data.repository.TaskRepository
import com.example.uth_smarttasks.ui.add.AddTaskScreen
import com.example.uth_smarttasks.ui.add.AddTaskViewModel
import com.example.uth_smarttasks.ui.common.TaskDetailViewModelFactory
import com.example.uth_smarttasks.ui.common.TaskListViewModelFactory
import com.example.uth_smarttasks.ui.detail.TaskDetailScreen
import com.example.uth_smarttasks.ui.detail.TaskDetailViewModel
import com.example.uth_smarttasks.ui.list.TaskListScreen
import com.example.uth_smarttasks.ui.list.TaskListViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    repository: TaskRepository
) {
    NavHost(
        navController = navController,
        startDestination = "list"
    ) {

        composable("list") {
            val listViewModel: TaskListViewModel = viewModel(
                factory = TaskListViewModelFactory(repository)
            )

            TaskListScreen(
                viewModel = listViewModel,
                onClick = { taskId ->
                    navController.navigate("detail/$taskId")
                }
            )
        }

        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")!!.toInt()

            val detailViewModel: TaskDetailViewModel = viewModel(
                factory = TaskDetailViewModelFactory(repository)
            )

            TaskDetailScreen(
                taskId = id,
                viewModel = detailViewModel,
                navController = navController
            )
        }
        composable("add") {
            val addViewModel: AddTaskViewModel =
                viewModel(factory = TaskViewModelFactory(repository))

            AddTaskScreen(
                viewModel = addViewModel,
                navController = navController
            )
        }

    }
}
