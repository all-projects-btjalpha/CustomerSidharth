package com.customersiddharth.MVVM.APIModel.VerifyMail

data class VerifyMailReq(
    val email: String,
    val otp: String
)