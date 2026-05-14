package com.yatheesha.nammavastra

object CartManager {

    val cartItems = mutableListOf<Product>()

    fun addToCart(product: Product) {

        cartItems.add(product)
    }
    fun removeFromCart(product: Product) {

        cartItems.remove(product)
    }
}