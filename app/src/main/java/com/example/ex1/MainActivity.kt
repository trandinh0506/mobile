package com.example.ex1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ex1.screens.ProfileScreen
import com.example.ex1.ui.theme.Ex1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ex1Theme {
                ProfileScreen(
                    name = "Junia Tran",
                    location = "Ho Chi Minh City, VN",
                )
            }
        }
    }
}