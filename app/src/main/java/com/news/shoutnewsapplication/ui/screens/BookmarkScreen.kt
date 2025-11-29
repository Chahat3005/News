package com.brucode.shoutnewsapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.brucode.mobileui.util.AppText
import com.brucode.shoutnewsapplication.R
import com.brucode.shoutnewsapplication.data.RecommendedItem
import com.brucode.shoutnewsapplication.ui.theme.LightPurple
import com.brucode.shoutnewsapplication.ui.theme.PrimaryBlack
import com.brucode.shoutnewsapplication.ui.theme.PrimaryGray
import com.brucode.shoutnewsapplication.ui.theme.White
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun BookmarkScreen(navController: NavHostController) {
    var bookmarkItems by remember {
        mutableStateOf(
            listOf(
                RecommendedItem(R.drawable.ui, "UI/UX Design", "A Simple Trick For Creating\nColor Palettes Quickly"),
                RecommendedItem(R.drawable.ui_2, "Art", "Six steps to creating a color\npalette"),
                RecommendedItem(R.drawable.colors, "Colors", "Creating Color Palette from\nworld around you"),
                RecommendedItem(R.drawable.ui, "UI/UX Design", "A Simple Trick For Creating\nColor Palettes Quickly"),
                RecommendedItem(R.drawable.ui_2, "Art", "Six steps to creating a color\npalette"),
                RecommendedItem(R.drawable.colors, "Colors", "Creating Color Palette from\nworld around you")
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(LightPurple, White)
                )
            )
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        AppText(
            text = "Bookmarks",
            color = PrimaryBlack,
            24,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(20.dp))

        if (bookmarkItems.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppText(
                    "Saved articles to the library",
                    PrimaryBlack,
                    16,
                    FontWeight.Normal
                )
                AppText(
                    "Clear All",
                    PrimaryBlack,
                    16,
                    FontWeight.Normal,
                    modifier = Modifier.clickable {
                        bookmarkItems = emptyList()
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (bookmarkItems.isEmpty()) {
            EmptyBookmarkScreen()
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(bookmarkItems) { bookmarkContent ->
                    BookmarkComponents(bookmark = bookmarkContent)
                }
            }
        }
    }
}

@Composable
fun BookmarkComponents(bookmark: RecommendedItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Image(
            painter = painterResource(id = bookmark.imageRes),
            contentDescription = bookmark.title,
            modifier = Modifier
                .size(96.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Column(modifier = Modifier.weight(1f)) {
            AppText(
                bookmark.title,
                PrimaryGray,
                14,
                FontWeight.Normal
            )
            Spacer(modifier = Modifier.height(8.dp))
            AppText(
                bookmark.subTitle,
                PrimaryBlack,
                16,
                FontWeight.SemiBold,
            )
        }
    }
}

@Composable
fun EmptyBookmarkScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(bottom = 60.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.bookmark),
                contentDescription = "No bookmarks icon",
                modifier = Modifier.size(90.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            AppText(
                text = "You haven't saved any articles\nyet. Start reading and\nbookmarking them now",
                color = PrimaryBlack,
                 16,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }
}
