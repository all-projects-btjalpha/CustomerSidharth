package com.nonbrokerage.MVVM.APIModel.FCM

data class FCMRequest(
    val device_token: String,
    val uid: String
)