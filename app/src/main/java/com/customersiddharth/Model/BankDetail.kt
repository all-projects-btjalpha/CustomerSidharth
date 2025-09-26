package com.customersiddharth.Model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class BankDetail(
    val state: String?,
    val city: String?,
    val pinCode: String,
    val bank_name: String,
    val ifsc_code: String,
    val bank_branch: String,
    val bank_number: String,
):Parcelable
