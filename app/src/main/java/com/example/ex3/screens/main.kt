package com.example.ex3.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    var operand1 by remember { mutableStateOf("") }
    var operand2 by remember { mutableStateOf("") }
    var operation by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    val operationMap: Map<String, Color> = mapOf(
        "+" to Color.Red,
        "-" to Color(0xFFFFA000), // dark yellow
        "*" to Color(0xFF00C853), // dark green
        "/" to Color.Blue
    )

    val calculate = {
        val num1 = operand1.toDoubleOrNull()
        val num2 = operand2.toDoubleOrNull()
        val isOperand1Invalid = operand1.isNotEmpty() && num1 == null
        val isOperand2Invalid = operand2.isNotEmpty() && num2 == null

        if (isOperand1Invalid || isOperand2Invalid) {
            val errorOperand = if (isOperand1Invalid && isOperand2Invalid) {
                "$operand1 Và $operand2"
            } else if (isOperand1Invalid) {
                operand1
            } else {
                operand2
            }
            result = "Lỗi: Toán hạng không phù hợp (${errorOperand})"

        } else  if (num1 == null || num2 == null || operation == "") {
            result = ""
        } else {
            val calculatedValue = when (operation) {
                "+" -> num1 + num2
                "-" -> num1 - num2
                "*" -> num1 * num2
                "/" -> if (num2 != 0.0) num1 / num2 else Double.NaN
                else -> Double.NaN
            }
            result = if (calculatedValue.isNaN()) {
                "Lỗi: Chia cho 0"
            } else {
                if (calculatedValue % 1.0 == 0.0) {
                    val value = calculatedValue.toLong().toString()
                    "Kết quả: $value"
                } else {
                    val value = calculatedValue.toString()
                    "Kết quả: $value"
                }
            }
        }
    }

    LaunchedEffect(operand1, operand2, operation) {
        calculate()
    }

    val horizontalPadding = 24.dp

    Scaffold {innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = horizontalPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(0.5f))

            Text(
                text = "Thực hành 03",
                color = Color.Black,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            OutlinedTextField(
                value = operand1,
                onValueChange = { operand1 = it },
                label = { Text(text = "Nhập toán hạng thứ nhất") },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                operationMap.forEach { (op, color) ->
                    val buttonModifier = Modifier
                        .weight(1.0f)
                        .then(
                            if (op == operation) {
                                Modifier.border(
                                    border = BorderStroke(4.dp, Color.Gray),
                                    shape = RoundedCornerShape(12.dp)
                                )
                            } else {
                                Modifier
                            }
                        )
                    Button(
                        onClick = { operation = op},
                        modifier = buttonModifier,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = color
                        )

                    ) {
                        Text(
                            text = op,
                            fontSize = 28.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = operand2,
                onValueChange = { operand2 = it },
                label = { Text(text = "Nhập toán hạng thứ hai") },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = result,
                color = Color.Black,
                modifier = Modifier.align(Alignment.Start),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.weight(1.0f))
        }
    }
}

