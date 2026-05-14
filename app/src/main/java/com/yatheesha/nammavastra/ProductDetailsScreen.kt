package com.yatheesha.nammavastra

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.foundation.clickable


@Composable
fun ProductDetailsScreen(
    navController: NavController,
    sareeName: String,
    sareePrice: String,
    imageRes: Int
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = {
                    navController.popBackStack()
                }
            ) {

                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = null
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Product Details",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,

            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .shadow(12.dp, RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp))
                .clickable { },

            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = sareeName,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = sareePrice,
            fontSize = 22.sp,
            color = Color(0xFF8B0000),
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "⭐ 4.8 Rating",
            color = Color(0xFFFF9800),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Fabric: Pure Handloom Cotton"
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Region: Karnataka"
        )


        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Weaver Story:",
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "This saree is handcrafted by local artisans preserving traditional weaving culture for generations."
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(

            onClick = {

                val product = Product(
                    name = sareeName,
                    price = sareePrice,
                    description = "Added from details page"
                )

                CartManager.addToCart(product)

                navController.navigate("cart")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(12.dp)

        ) {

            Icon(
                Icons.Default.ShoppingCart,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Add To Cart"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(

            onClick = {

                val product = Product(
                    name = sareeName,
                    price = sareePrice,
                    description = "Added to wishlist"
                )

                WishlistManager.addToWishlist(product)

                navController.navigate("wishlist")
            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Icon(
                Icons.Default.Favorite,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Add To Wishlist")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(

            onClick = {

                navController.navigate("order")
            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Buy Now")
        }
    }
}