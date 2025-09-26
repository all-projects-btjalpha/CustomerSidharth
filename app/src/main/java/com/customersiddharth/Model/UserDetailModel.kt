package com.customersiddharth.Model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserDetailModel(
    val firstName : String,
    val middleName : String,
    val lastName: String,
    val primaryNumber: String,
    val secondaryNumber: String,
    val gender: String,
    val email: String,
    val dob: String,
    val userProfileImg: String,
    val aadhaarNo:String,
    val aadhaarImageUriFront:String,
    val aadhaarImageUriBack:String,
    val panCardNo:String?,
    val panImageUriFront:String?,
    val panImageUriBack:String?,
    val gstImage:String,
    val gstNo:String,
    val latitude:String?,
    val longitude:String?,
    val shopImage:String?
) : Parcelable