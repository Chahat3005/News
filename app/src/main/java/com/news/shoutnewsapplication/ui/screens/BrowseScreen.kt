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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.brucode.mobileui.util.AppText
import com.brucode.shoutnewsapplication.R
import com.brucode.shoutnewsapplication.data.FeaturedClass
import com.brucode.shoutnewsapplication.data.RecommendedItem
import com.brucode.shoutnewsapplication.data.Sports
import com.brucode.shoutnewsapplication.ui.theme.Black
import com.brucode.shoutnewsapplication.ui.theme.LightPurple
import com.brucode.shoutnewsapplication.ui.theme.PrimaryBlack
import com.brucode.shoutnewsapplication.ui.theme.PrimaryGray
import com.brucode.shoutnewsapplication.ui.theme.Purple
import com.brucode.shoutnewsapplication.ui.theme.Transparent
import com.brucode.shoutnewsapplication.ui.theme.White

object BrowseCategories {
    const val RANDOM = "Random"
    const val SPORTS = "Sports"
    const val GAMING = "Gaming"
    const val POLITICS = "Politics"
}

@Composable
fun BrowseScreen(navController: NavHostController) {
    val featuredList = listOf(
        FeaturedClass(
            icon = R.drawable.politics,
            title = "The latest situation in the presidential election",
            tag = "hot info",
            onClick = {navController.navigate("article_detail_screen")}
        ), FeaturedClass(
            icon = R.drawable.art, title = "An updated page", tag = "Art", isArt = true
        )
    )

    val recommendedItems = listOf(
        RecommendedItem(
            R.drawable.ui, "UI/UX Design", "A Simple Trick For Creating\nColor Palettes Quickly"
        ), RecommendedItem(
            R.drawable.ui_2, "Art", "Six steps to creating a color\npalette"
        ), RecommendedItem(
            R.drawable.colors, "Colors", "Creating Color Palette from\nworld around you"
        )
    )

    val sportsItems = listOf(
        Sports(R.drawable.sports, "What's happened in the \nworld of sports?", onClick = {navController.navigate("sports_detail_screen")}),
        Sports(R.drawable.sports_2, "A new runner has been \ndiscovered in the world")
    )

    val categoryPills = listOf(BrowseCategories.RANDOM, BrowseCategories.SPORTS, BrowseCategories.GAMING, BrowseCategories.POLITICS)

    var selectedCategory by remember { mutableStateOf(BrowseCategories.RANDOM) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(LightPurple, White)
                )
            )
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        AppText("Browse", Black, 24, FontWeight.SemiBold)
        AppText(
            "Discover things of this world",
            Black.copy(alpha = 0.7f),
            14,
            FontWeight.Normal,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp)),
            placeholder = { AppText("Search", PrimaryGray, 16, FontWeight.Medium) },
            leadingIcon = {
                Image(
                    painter = painterResource(R.drawable.search),
                    contentDescription = "Search",
                    colorFilter = ColorFilter.tint(PrimaryGray),
                    modifier = Modifier.size(20.dp)
                )
            },
            trailingIcon = {
                Image(
                    painter = painterResource(id = R.drawable.mic),
                    contentDescription = "Voice search",
                    colorFilter = ColorFilter.tint(PrimaryGray),
                    modifier = Modifier.size(20.dp)
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Transparent,
                unfocusedBorderColor = Transparent,
                focusedContainerColor = White,
                unfocusedContainerColor = White
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categoryPills) { category ->
                CategoryPill(
                    text = category,
                    isSelected = selectedCategory == category,
                    onClick = { selectedCategory = category }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        when (selectedCategory) {
            BrowseCategories.RANDOM -> {
                FeaturedContent(navController = navController, featuredList = featuredList,
                    recommendedItems = recommendedItems)
            }
            BrowseCategories.SPORTS -> {
                SportsContent(navController= navController, sportsItems = sportsItems,
                    onClick = {
                        navController.navigate("sports_article_screen")
                    })
            }
            else -> {
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp), contentAlignment = Alignment.Center) {
                    AppText(text = "Content for $selectedCategory", PrimaryBlack, 18, FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
fun CategoryPill(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val selectedBrush = Brush.verticalGradient(colors = listOf(Black, Purple))
    val unselectedBrush = Brush.verticalGradient(colors = listOf(White, White))

    Box(
        modifier = Modifier
            .height(38.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(brush = if (isSelected) selectedBrush else unselectedBrush)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        AppText(
            text = text,
            color = if (isSelected) White else PrimaryGray,
             14,
            fontWeight = FontWeight.Medium
        )
    }
}


@Composable
fun FeaturedContent(navController: NavHostController, featuredList: List<FeaturedClass>, recommendedItems: List<RecommendedItem>) {
    Column {
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(featuredList) { lists ->
                FeaturedCard(featuredClass = lists, onClick = {navController.navigate("article_detail_screen")})
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppText("Recommended for you", PrimaryBlack, 20, FontWeight.SemiBold)
            AppText("See All", PrimaryGray, 14, FontWeight.Medium,
                modifier = Modifier.clickable(
                    onClick = { navController.navigate("bookmark_screen") }
                ))
        }
        Spacer(modifier = Modifier.height(12.dp))
        LazyColumn(
            modifier = Modifier.height(300.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(recommendedItems) { recom ->
                RecommendedItem(recommendedItem = recom)
            }
        }
    }
}

@Composable
fun SportsContent(navController: NavHostController, sportsItems: List<Sports>,onClick: () -> Unit) {
    Column {
        AppText("Sports News", PrimaryBlack, 20, FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(12.dp))
        LazyColumn(
            modifier = Modifier.height(600.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(sportsItems) { sportItem ->
                Sports(sports = sportItem, onClick={navController.navigate("sports_detail_screen")})
            }
        }
    }
}


@Composable
fun FeaturedCard(
    featuredClass: FeaturedClass,
    onClick: () -> Unit,
) {
    var isSelected by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .size(256.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)

    ) {
        Image(
            painter = painterResource(id = featuredClass.icon),
            contentDescription = "Featured Icon",
            modifier = Modifier.fillMaxSize()
        )
        Image(
            painter = painterResource(if (isSelected) R.drawable.save_filled else R.drawable.save),
            contentDescription = "Bookmark",
            colorFilter = ColorFilter.tint(White),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp)
                .size(20.dp)
                .clickable { isSelected = !isSelected }
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            AppText(
                text = featuredClass.tag, White.copy(alpha = 0.8f), 12, FontWeight.Normal

            )

            Spacer(modifier = Modifier.height(4.dp))

            AppText(
                text = featuredClass.title, White, 14, fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun RecommendedItem(recommendedItem: RecommendedItem) {
    Surface(
        modifier = Modifier
            .width(336.dp)
            .height(96.dp),
        shape = RoundedCornerShape(12.dp),
        color = White
    ) {
        Row(
            modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(White)
            ) {
                Image(
                    painter = painterResource(id = recommendedItem.imageRes),
                    contentDescription = "UI/UX Design",
                    modifier = Modifier
                        .fillMaxSize()
                        .size(96.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {
                AppText(
                    recommendedItem.title, PrimaryGray, 14, FontWeight.Normal
                )
                Spacer(modifier = Modifier.height(10.dp))
                AppText(
                    recommendedItem.subTitle,
                    PrimaryBlack,
                    15,
                    FontWeight.SemiBold,
                )
            }
        }
    }
}


@Composable
fun Sports(sports: Sports, onClick: () -> Unit){
    var isSelected by remember { mutableStateOf(false) }
    Surface(
        modifier = Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        color = White,
        shadowElevation = 2.dp
    ) {
        Column {
            Image(
                painter = painterResource(sports.imageRes),
                contentDescription = sports.title,
                modifier = Modifier.fillMaxWidth()
                    .height(192.dp)
            )

            Row(modifier = Modifier.fillMaxWidth()
                .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                AppText(
                    sports.title,
                    PrimaryBlack,
                    16,
                    FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Image(
                    painter = painterResource(if (isSelected) R.drawable.save_filled else R.drawable.save),
                    contentDescription = "Bookmark",
                    colorFilter = ColorFilter.tint(PrimaryGray),
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { isSelected = !isSelected }
                )
            }
        }
    }
}
