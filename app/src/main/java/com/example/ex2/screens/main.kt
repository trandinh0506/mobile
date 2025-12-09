package com.example.ex2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    var textInput by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    var number by remember { mutableIntStateOf(0) }

    val createBoxes = {
        errorMessage = null
        val numInput = textInput.toIntOrNull()

        if (numInput == null) {
            errorMessage = "Dữ liệu không hợp lệ"
        } else if (numInput <= 0 ) {
            errorMessage = "Số lượng phải lớn hơn 0"
        } else {
            number = numInput
        }
    }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = modifier.weight(0.5f))

            Text(
                text = "Thực Hành 2",
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = textInput,
                    onValueChange = { textInput = it },
                    label = { Text("Nhập vào số lượng") },
                    modifier = Modifier.weight(1.0f),
                    shape = RoundedCornerShape(16.dp)
                )

                Button(
                    onClick = createBoxes,
                    modifier = Modifier.height(48.dp)
                ) {
                    Text("Tạo")
                }

            }
            errorMessage?.let {
                Text(
                    text = it,
                    color = Color.Red
                )
            }
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(number) { i ->
                    NumberBox(number = i + 1)
                }
            }

            Spacer(modifier = modifier.weight(1.0f))
        }

    }
}

@Composable
fun NumberBox(number: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Red, RoundedCornerShape(16.dp))
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "$number",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp
        )
    }
}