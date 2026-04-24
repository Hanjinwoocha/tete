package com.example.tete

import java.io.Serializable

data class Order(
    val customerName: String,
    val productName: String,
    val quantity: Int
) : Serializable
