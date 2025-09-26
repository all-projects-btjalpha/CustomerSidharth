package com.nonbrokerage.MVVM.APIModel.Auth.Register

data class RegisterWithPhoneRequest(
    val fullname: String,
    val phone_code: String,
    val mobileNumber: String,
    val profileimg: String?
)

