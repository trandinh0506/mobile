package com.example.uth_smarttasks.model

import androidx.room.Entity
import androidx.room.PrimaryKey

data class TaskResponse(
    val isSuccess: Boolean,
    val message: String,
    val data: List<Task>
)

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey val id: Int,
    val title: String,
    val description: String?,
    val status: String?,
    val priority: String?,
    val category: String?,
    val dueDate: String?,
    val createdAt: String?,
    val updatedAt: String?
)
