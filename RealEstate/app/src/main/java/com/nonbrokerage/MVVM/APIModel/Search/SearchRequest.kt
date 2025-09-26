package com.nonbrokerage.MVVM.APIModel.Search

data class SearchRequest(
    val category: String,
    val search_input: String,
    val page: String,
    val uid: String
)