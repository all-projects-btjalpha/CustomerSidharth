package com.reatailers.MVVM.APIModel.Locations.States

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class AllStatesResponse(
    val msg: String,
    val states: List<State>,
    val status: String
)
@Parcelize
data class State(
    val country_id: String,
    val id: String,
    val img_url: String,
    val name: String
) : Parcelable