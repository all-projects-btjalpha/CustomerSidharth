package com.customersiddharth.MVVM.APIModel.GetCustomer

data class GetCustomerRes(
    val customer: Customer,
    val emi_list: List<Emi>,
    val msg: String,
    val status: String
) {
    data class Customer(
        val aadhaar_back: Any,
        val aadhaar_front: Any,
        val aadhaar_num: String,
        val approve: String,
        val customer_id: Any,
        val date: String,
        val digital_sign: Any,
        val dob: Any,
        val email: Any,
        val first_name: Any,
        val gender: Any,
        val id: Any,
        val last_name: Any,
        val mid_name: Any,
        val monthly_salary: Any,
        val occupation: Any,
        val pan_back: Any,
        val pan_front: Any,
        val pan_number: Any,
        val primary_num: Any,
        val profile: Any,
        val rid: String,
        val second_num: Any,
        val status: String,
        val time: String,
        val trash: Any
    )

    data class Emi(
        val additional_pay: String,
        val cid: String,
        val city: String,
        val date: String,
        val down_payment: String,
        val emi_date: String,
        val emi_id: String,
        val id: String,
        val imei_number: String,
        val loan_amount: String,
        val password: String,
        val penalty: Any,
        val pid: String,
        val state: String,
        val status: String,
        val tenure_month: String,
        val time: String,
        val trash: String
    )
}