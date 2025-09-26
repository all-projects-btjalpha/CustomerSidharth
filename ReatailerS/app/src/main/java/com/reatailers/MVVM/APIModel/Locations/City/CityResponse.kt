package com.reatailers.MVVM.APIModel.Locations.City

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class CityResponse(
    val cities: List<City>,
    val msg: String,
    val status: String
)
@Parcelize
data class City(
    val city: String,
    val id: String,
    val state_id: String
) : Parcelable