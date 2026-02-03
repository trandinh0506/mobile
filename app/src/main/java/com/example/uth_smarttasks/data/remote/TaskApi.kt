package com.example.uth_smarttasks.data.remote

import com.example.uth_smarttasks.model.TaskDetailResponse
import com.example.uth_smarttasks.model.TaskResponse
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Path

interface TaskApi {

    @GET("tasks")
    suspend fun getTasks(): TaskResponse

    @GET("task/{id}")
    suspend fun getTaskDetail(
        @Path("id") id: Int
    ): TaskDetailResponse

    @DELETE("task/{id}")
    suspend fun deleteTask(
        @Path("id") id: Int
    ): Response<Unit>
}
