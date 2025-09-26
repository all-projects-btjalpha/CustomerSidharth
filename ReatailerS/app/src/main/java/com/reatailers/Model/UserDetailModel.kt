package com.reatailers.Model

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
    val email: String) : Parcelable
