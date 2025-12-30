package com.example.ex6

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Book(
    val id: Int,
    val title: String,
    var isBorrowed: Boolean = false 
)

data class Staff(
    val id: Int,
    val name: String,
    val borrowedBooks: MutableList<Book> = mutableListOf()
)
