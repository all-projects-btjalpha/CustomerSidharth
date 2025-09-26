package com.customersiddharth.MVVM.APIModel.DashboardApi

data class DashBoardRes(
    val counts: Counts,
    val msg: String,
    val status: String
) {
    data class Counts(
        val Active: Int,
        val Cancelled: Int,
        val Completed: Int,
        val Pending: Int
    )
}