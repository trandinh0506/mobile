package com.example.ex5

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun mainScreen() {
    val paymentMethods = remember {
        listOf(PayPalPayment(), GooglePayPayment(), ApplePayPayment())
    }

    var selectedMethod by remember { mutableStateOf<PaymentMethod?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            if (selectedMethod != null) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = selectedMethod!!.logoResId),
                        contentDescription = null,
                        modifier = Modifier.size(120.dp)
                    )
                    Text(
                        text = selectedMethod!!.name,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            } else {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_add), 
                    contentDescription = null,
                    modifier = Modifier.size(60.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        paymentMethods.forEach { method ->
            PaymentOptionItem(
                method = method,
                isSelected = selectedMethod == method,
                onSelect = { selectedMethod = method }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.weight(1f))

        if (selectedMethod != null) {
            Button(
                onClick = { selectedMethod?.processPayment(100.0) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4285F4))
            ) {
                Text(text = "Continue", fontSize = 18.sp, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.weight(0.2f))
    }
}

@Composable
fun PaymentOptionItem(
    method: PaymentMethod,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = if (isSelected) Color(0xFF4285F4) else Color.LightGray,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable { onSelect() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = isSelected,
            onClick = { onSelect() }
        )
        Text(
            text = method.name,
            modifier = Modifier.weight(1f),
            fontSize = 16.sp
        )
        Image(
            painter = painterResource(id = method.logoResId),
            contentDescription = null,
            modifier = Modifier.height(24.dp)
        )
    }
}
