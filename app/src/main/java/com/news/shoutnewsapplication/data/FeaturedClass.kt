package com.brucode.shoutnewsapplication.data

import androidx.compose.ui.Modifier

data class FeaturedClass(
    val icon: Int,
    val title: String,
    val tag: String,
    val isArt: Boolean = false,
    val onClick: () -> Unit = {}
)
