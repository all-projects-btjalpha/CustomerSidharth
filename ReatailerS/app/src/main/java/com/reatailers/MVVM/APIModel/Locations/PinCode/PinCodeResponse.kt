package com.reatailers.MVVM.APIModel.Locations.PinCode

data class PinCodeResponse(
    val msg: String,
    val pincodes: List<String>,
    val status: String
)