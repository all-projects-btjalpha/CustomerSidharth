package com.customersiddharth.Model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserLocationModel(
    val state: String?,
    val city: String?,
    val pinCode: String,
    val userDetailModel: UserDetailModel) :
    Parcelable
