package com.yatheesha.nammavastra

object WishlistManager {

    val wishlistItems = mutableListOf<Product>()

    fun addToWishlist(product: Product) {

        wishlistItems.add(product)
    }
}