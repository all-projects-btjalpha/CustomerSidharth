package com.customersiddharth.MVVM.APIModel.DashboardApi

data class DashBoardRequest(
    val end_date: String,
    val retailer_id: String,
    val start_date: String
)