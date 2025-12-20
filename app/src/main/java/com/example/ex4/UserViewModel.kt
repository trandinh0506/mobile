package com.example.ex4

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

sealed interface ProfileUiState {
    object Loading : ProfileUiState 
    data class Success(val user: UserProfile) : ProfileUiState 
    data class Error(val message: String) : ProfileUiState }

class UserViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<ProfileUiState>(ProfileUiState.Loading)
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadUserData()
    }

    fun loadUserData() {
        viewModelScope.launch {
            _uiState.value = ProfileUiState.Loading
            delay(2000) 

            val randomOutcome = Random.nextInt(1, 4)
            _uiState.value = when (randomOutcome) {
                1 -> {
                    ProfileUiState.Success(
                        UserProfile(
                            id = "123",
                            username = "mobile",
                            displayName = "Junia Tran",
                            bio = "Android dev with kotlin & Jetpack Compose",
                            age = 20,
                            hasCustomAvatar = true
                        )
                    )
                }
                2 -> { 
                    ProfileUiState.Success(
                        UserProfile(
                            id = "456",
                            username = "mystery_user",
                           
                        )
                    )
                }
                else -> {
                    ProfileUiState.Error("Không thể kết nối đến máy chủ.")

                }
            }
        }
    }
}
