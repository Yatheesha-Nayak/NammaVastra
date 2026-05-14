package com.yatheesha.nammavastra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            Surface(
                color = MaterialTheme.colorScheme.background
            ) {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "splash"
                ) {
                    composable("splash") {
                        SplashScreen(navController)
                    }

                    composable("login") {
                        LoginScreen(navController)
                    }

                    composable("signup") {
                        SignupScreen(navController)
                    }

                    composable("home") {
                        HomeScreen(navController)
                    }
                    composable(
                        "details/{name}/{price}/{imageRes}"
                    ) { backStackEntry ->

                        val name =
                            backStackEntry.arguments?.getString("name") ?: ""

                        val price =
                            backStackEntry.arguments?.getString("price") ?: ""
                        val imageRes =
                            backStackEntry.arguments
                                ?.getString("imageRes")
                                ?.toInt() ?: R.drawable.cotton_saree
                        ProductDetailsScreen(
                            navController,
                            name,
                            price,
                            imageRes
                        )
                    }
                    composable("firestore") {
                        FirestoreScreen(navController)
                    }
                    composable("cart") {
                        CartScreen(navController)
                    }

                    composable("wishlist") {
                        WishlistScreen()
                    }

                    composable("profile") {
                        ProfileScreen(navController)
                    }
                    composable("payment") {
                        PaymentScreen(navController)
                    }
                    composable("order") {
                        OrderScreen()
                    }

                    composable("history") {
                        OrderHistoryScreen()
                    }


                }
            }
        }
    }
}