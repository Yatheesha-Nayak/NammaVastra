package com.yatheesha.nammavastra

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(

    val route: String,
    val title: String,
    val icon: ImageVector
) {

    object Home : BottomNavItem(
        "firestore",
        "Home",
        Icons.Default.Home
    )

    object Cart : BottomNavItem(
        "cart",
        "Cart",
        Icons.Default.ShoppingCart
    )

    object Wishlist : BottomNavItem(
        "wishlist",
        "Wishlist",
        Icons.Default.Favorite
    )

    object Profile : BottomNavItem(
        "profile",
        "Profile",
        Icons.Default.Person
    )
}