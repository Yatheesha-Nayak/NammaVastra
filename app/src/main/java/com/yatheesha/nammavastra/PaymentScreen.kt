package com.yatheesha.nammavastra

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun PaymentScreen(
    navController: NavController
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF3E0),
                        Color(0xFFFCE4EC),
                        Color.White
                    )
                )
            )
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Payment Method 💳",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(30.dp))

        PaymentCard(
            icon = {
                Icon(
                    Icons.Default.ShoppingCart,
                    contentDescription = null,
                    tint = Color(0xFF8B0000)
                )
            },
            title = "Credit / Debit Card"
        )

        Spacer(modifier = Modifier.height(20.dp))

        PaymentCard(
            icon = {
                Icon(
                    Icons.Default.Home,
                    contentDescription = null,
                    tint = Color(0xFF8B0000)
                )
            },
            title = "UPI Payment"
        )

        Spacer(modifier = Modifier.height(20.dp))

        PaymentCard(
            icon = {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    tint = Color(0xFF8B0000)
                )
            },
            title = "Cash On Delivery"
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(

            onClick = {

                navController.navigate("order")
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF8B0000)
            ),

            shape = RoundedCornerShape(16.dp)

        ) {

            Text(
                text = "Proceed Payment",
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun PaymentCard(
    icon: @Composable () -> Unit,
    title: String
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            icon()

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = title,
                color = Color.Black,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}