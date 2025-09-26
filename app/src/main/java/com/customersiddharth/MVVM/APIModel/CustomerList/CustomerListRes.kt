package com.customersiddharth.MVVM.APIModel.CustomerList

data class CustomerListRes(
    val customers: List<Customer>,
    val msg: String,
    val status: String,
    val total_customer: String
) {
    data class Customer(
        val aadhaar_num: String,
        val approve: String,
        val customer_id: String,
        val date: String,
        val dob: String,
        val email: String,
        val first_name: String,
        val gender: String,
        val id: String,
        val last_name: String,
        val mid_name: String,
        val monthly_salary: String,
        val occupation: String,
        val pan_number: String,
        val primary_num: String,
        val profile: String,
        val rid: String,
        val second_num: String,
        val status: String,
        val time: String,
        val trash: String
    )
}