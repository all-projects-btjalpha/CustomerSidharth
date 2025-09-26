package com.customersiddharth.MVVM.APIModel.Product

data class ProductResponse(
    val msg: String,
    val product: Product,
    val status: String
)
data class Product(
    val date_time: String,
    val description: String,
    val id: String,
    val image: String,
    val pid: String,
    val price: String,
    val prod_link: String,
    val status: String,
    val title: String,
    val trash: String
)