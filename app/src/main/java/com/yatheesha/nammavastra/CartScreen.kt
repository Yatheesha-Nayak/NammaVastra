package com.yatheesha.nammavastra

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Button
import androidx.navigation.NavController

@Composable
fun CartScreen(
    navController: NavController
) {

    val cartItems = CartManager.cartItems
    if (cartItems.isEmpty()) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "Your cart is empty 🛒",
                fontSize = 24.sp
            )
        }

        return
    }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(cartItems) { product ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = product.name,
                            fontSize = 22.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = product.price,
                            fontSize = 18.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Quantity: ${product.quantity}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        Button(

                            onClick = {

                                CartManager.removeFromCart(product)
                            }

                        ) {

                            Text("Remove")
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

        val totalPrice = cartItems.sumOf {

            it.price
                .replace("₹", "")
                .toIntOrNull() ?: 0
        }

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Total Amount",
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "₹$totalPrice",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(20.dp))

                Button(

                    onClick = {

                        navController.navigate("payment")
                    },

                    modifier = Modifier.fillMaxWidth()

                ) {

                    Text("Place Order")
                }
            }
        }
    }
}