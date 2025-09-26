package com.customersiddharth.MVVM.APIModel.GetEmiDetails

data class GetEmiDetailRes(
    val emi_details: EmiDetails,
    val emi_schedule: List<EmiSchedule>,
    val msg: String,
    val status: String
) {
    data class EmiDetails(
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
        val loan_per_month: Double,
        val name: String,
        val password: String,
        val penalty: String,
        val pid: String,
        val state: String,
        val state_tax_amt: Double,
        val status: String,
        val subtotal_loan_amt: Int,
        val tenure_month: String,
        val time: String,
        val total_loan: Double,
        val trash: String
    )

    data class EmiSchedule(
        val bounce_price: String,
        val emi_date: String,
        val emi_id: String,
        val emi_per_month: Double,
        val pay_status: Int,
        val total_pay_loan: Double
    )
}