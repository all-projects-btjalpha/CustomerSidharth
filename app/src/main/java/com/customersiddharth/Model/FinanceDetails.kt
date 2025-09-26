package com.customersiddharth.Model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class FinanceDetails(
    val state: String?,
    val city: String?,
    val tender_month: String,
    val down_payment: String,
    val additional_pay: String,
    val loan_amount: String,
    val userProfileImage: String?,
    val customerId: String,
): Parcelable
