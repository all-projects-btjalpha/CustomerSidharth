package com.customersiddharth.MVVM.APIModel.CustomerDetails

data class CustomerDetailsReq(
    val aadhaar_back: String,
    val aadhaar_front: String,
    val cid: String,
    val dob: String,
    val email: String,
    val first_name: String,
    val gender: String,
    val last_name: String,
    val mid_name: String,
    val monthly_salary: String,
    val occupation: String,
    val pan_back: String,
    val pan_front: String,
    val pan_number: String,
    val primary_number: String,
    val second_number: String
)