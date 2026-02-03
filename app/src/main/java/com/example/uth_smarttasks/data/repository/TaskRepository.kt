package com.example.uth_smarttasks.data.repository

import com.example.uth_smarttasks.data.local.TaskDao
import com.example.uth_smarttasks.data.remote.TaskApi
import com.example.uth_smarttasks.model.Task

class TaskRepository(
    private val api: TaskApi,
    private val dao: TaskDao
) {

    suspend fun getTasks(): List<Task> {
        return try {
            val response = api.getTasks()
            dao.insertTasks(response.data)
            response.data
        } catch (e: Exception) {
            dao.getAllTasks()
        }
    }

    suspend fun getTaskDetail(id: Int) =
        api.getTaskDetail(id)

    suspend fun deleteTask(id: Int) {
        api.deleteTask(id)
        dao.deleteTask(id)
    }
}
