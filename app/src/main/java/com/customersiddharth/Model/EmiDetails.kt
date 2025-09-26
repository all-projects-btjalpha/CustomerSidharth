package com.customersiddharth.Model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class EmiDetails(
    val productId:String,
    val state: String?,
    val city: String?,
    val imei_number: String,
    val tender_month: String,
    val down_payment: String,
    val additional_pay: String?,
    val loan_amount: String,
    val userProfileImage: String?,
    val customerId: String,
    val imei_number_second: String?
):Parcelable
