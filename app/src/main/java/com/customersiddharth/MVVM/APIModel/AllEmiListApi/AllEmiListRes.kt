package com.customersiddharth.MVVM.APIModel.AllEmiListApi

data class AllEmiListRes(
    val emi_details: List<EmiDetail>,
    val msg: String,
    val status: String
) {
    data class EmiDetail(
        val additional_pay: String,
        val cid: String,
        val city: String,
        val date: String,
        val down_payment: String,
        val emi_date: String,
        val emi_id: String,
        val id: String,
        val imei_number_one: String,
        val imei_number_two: String,
        val loan_amount: String,
        val password: String,
        val penalty: String,
        val pid: String,
        val state: String,
        val status: String,
        val tenure_month: String,
        val time: String,
        val trash: String
    )
}