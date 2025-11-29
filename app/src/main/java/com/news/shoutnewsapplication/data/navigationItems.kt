package com.brucode.shoutnewsapplication.data

import com.brucode.shoutnewsapplication.R
import com.brucode.shoutnewsapplication.ui.Routes

val navigationItems = listOf(
    NavigationItem(
        icon = R.drawable.home,
        route = Routes.BrowseScreen.routes
    ),
    NavigationItem(
        icon = R.drawable.categories,
        route = Routes.CategoriesScreen.routes
    ),
    NavigationItem(
        icon = R.drawable.save,
        route = Routes.BookmarkScreen.routes
    ),
    NavigationItem(
        icon = R.drawable.person,
        route = Routes.ProfileScreen.routes
    )
)