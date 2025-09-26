package com.customersiddharth.MVVM.APIModel.ProductList

data class ProductsListResponse(
    val msg: String,
    val products: List<Product>,
    val status: String,
    val total_products: String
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