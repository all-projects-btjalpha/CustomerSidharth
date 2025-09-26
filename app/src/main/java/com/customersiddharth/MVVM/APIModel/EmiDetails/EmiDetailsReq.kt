package com.customersiddharth.MVVM.APIModel.EmiDetails

data class EmiDetailsReq(
    val additional_pay: String,
    val cid: String,
    val city: String,
    val digital_sign: String,
    val down_payment: String,
    val imei_number_one: String,
    val imei_number_two: String,
    val loan_amount: String,
    val pid: String,
    val profile: String,
    val state: String,
    val tenure_month: String
)