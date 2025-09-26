package com.customersiddharth.MVVM.APIModel.PayEmiCash

data class PayEmiCashReq(
    val emi_id: String,
    val pay_date: String,
    val pay_image: String,
    val pay_price: String,
    val retailer_date: String,
    val total_price: String
)