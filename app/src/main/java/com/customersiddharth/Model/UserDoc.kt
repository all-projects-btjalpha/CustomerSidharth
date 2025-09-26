package com.customersiddharth.Model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserDoc(
    val gstNumber : String,
    val aadhaarNumber: String,
    val panNumber :String,
    val gstImage: String,
    val aadhaarImage: String,
    val panImage : String,
    val userLocationModel : UserLocationModel
    ) : Parcelable
