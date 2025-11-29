package com.brucode.shoutnewsapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.brucode.mobileui.util.AppText
import com.brucode.shoutnewsapplication.R
import com.brucode.shoutnewsapplication.ui.theme.Black
import com.brucode.shoutnewsapplication.ui.theme.DarkBlack
import com.brucode.shoutnewsapplication.ui.theme.LightGray
import com.brucode.shoutnewsapplication.ui.theme.LightPurple
import com.brucode.shoutnewsapplication.ui.theme.PrimaryBlack
import com.brucode.shoutnewsapplication.ui.theme.Purple
import com.brucode.shoutnewsapplication.ui.theme.White
import kotlin.collections.chunked
import kotlin.collections.forEach

@Composable
fun CategoriesScreen(navController: NavHostController){
    val topics = listOf(
        stringResource(R.string.sports),
        stringResource(R.string.politics),
        stringResource(R.string.life),
        stringResource(R.string.gaming),
        stringResource(R.string.animals),
        stringResource(R.string.nature),
        stringResource(R.string.food),
        stringResource(R.string.art),
        stringResource(R.string.history),
        stringResource(R.string.fashion), stringResource(R.string.covid_19),
        stringResource(R.string.middle_east)
    )

    val selectedTopics = remember { mutableStateListOf<String>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        LightPurple,
                        White
                    )
                )
            )
    ) {
        Spacer(modifier = Modifier.height(30.dp))
        AppText(
            stringResource(R.string.categories),
            PrimaryBlack,
            24,
            FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))

        AppText(
            stringResource(R.string.thousands_of_articles_in_each_category),
            DarkBlack,
            16,
            FontWeight.Normal,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(40.dp))
        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            topics.chunked(2).forEach { rowTopics ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowTopics.forEach { topic ->
                        val isSelected = selectedTopics.contains(topic)
                        val topicModifier = if (isSelected) {
                            Modifier.background(
                                brush = Brush.verticalGradient(
                                    listOf(
                                        Black,
                                        Purple
                                    )
                                )
                            )
                        } else {
                            Modifier.background(White)
                        }

                        Box(
                            modifier = Modifier
                                .width(180.dp)
                                .height(80.dp)
                                .shadow(
                                    elevation = if (isSelected) 6.dp else 5.dp,
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .clip(RoundedCornerShape(14.dp))
                                .then(topicModifier)
                                .clickable {
                                    if (isSelected) {
                                        selectedTopics.remove(topic)
                                    } else {
                                        selectedTopics.add(topic)
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Row(modifier = Modifier,
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically) {
                                AppText(
                                    topic,
                                    if (isSelected) White else PrimaryBlack,
                                    18,
                                   FontWeight.SemiBold,
                                )
                            }
                        }
                    }

                    if (rowTopics.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}