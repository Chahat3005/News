package com.brucode.shoutnewsapplication.data

data class Sports(
    val imageRes: Int,
    val title: String,
    val onClick: () -> Unit = {}
)
