package com.customersiddharth.MVVM.APIModel.TenureLoanLimit

data class RetailerLimitRes(
    val loan_limit: String,
    val msg: String,
    val retailer_id: String,
    val status: String,
    val tenure: List<String>
)