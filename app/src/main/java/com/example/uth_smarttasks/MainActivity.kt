package com.example.uth_smarttasks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.uth_smarttasks.data.local.AppDatabase
import com.example.uth_smarttasks.data.remote.RetrofitClient
import com.example.uth_smarttasks.data.repository.TaskRepository
import com.example.uth_smarttasks.navigation.AppNavGraph
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "task_db"
        ).build()

        val repository = TaskRepository(
            api = RetrofitClient.api,
            dao = db.taskDao()
        )

        setContent {
            val navController = rememberNavController()

            AppNavGraph(
                navController = navController,
                repository = repository
            )
        }
    }
}

