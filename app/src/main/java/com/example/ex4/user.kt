package com.example.ex4

data class UserProfile(
    val id: String,
    val username: String,
    val displayName: String? = null,
    val bio: String? = null,
    val age: Int? = null,
    val hasCustomAvatar: Boolean? = null 
)
