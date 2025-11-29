package com.brucode.shoutnewsapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.brucode.mobileui.util.AppText
import com.brucode.shoutnewsapplication.R
import com.brucode.shoutnewsapplication.ui.theme.Black
import com.brucode.shoutnewsapplication.ui.theme.DarkGray
import com.brucode.shoutnewsapplication.ui.theme.LightGray
import com.brucode.shoutnewsapplication.ui.theme.LightGreen
import com.brucode.shoutnewsapplication.ui.theme.LightRed
import com.brucode.shoutnewsapplication.ui.theme.PrimaryBlack
import com.brucode.shoutnewsapplication.ui.theme.Purple
import com.brucode.shoutnewsapplication.ui.theme.Red
import com.brucode.shoutnewsapplication.ui.theme.Transparent
import com.brucode.shoutnewsapplication.ui.theme.White

@Composable
fun SportsArticleScreen(navController: NavHostController) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
        ) {
            Image(
                painter = painterResource(R.drawable.sports),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth()
                    .height(392.dp)
            )
            Column {

                Spacer(modifier = Modifier.height(40.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    IconButton(
                        onClick = {navController.popBackStack()}, modifier = Modifier.background(Transparent)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(
                        onClick = {}, modifier = Modifier.background(Transparent)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.save),
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(White),
                            modifier = Modifier.size(20.dp)
                        )
                    }

                }
                Spacer(modifier = Modifier.height(60.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        modifier = Modifier
                            .width(99.dp)
                            .height(32.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Black, Purple
                                    )
                                )
                            ), contentAlignment = Alignment.Center
                    ) {
                        AppText(
                            "Sports", White, 12, FontWeight.SemiBold
                        )
                    }

                    Image(
                        painter = painterResource(R.drawable.share),
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(White),
                        modifier = Modifier
                            .offset(y = -40.dp)
                            .size(20.dp)
                    )
                }

                AppText(
                    "Rising Gymnastics Star Wins Gold\nwith Flawless Routine",
                    White,
                    20,
                    FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.john),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Column(
                        modifier = Modifier.padding(start = 10.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        AppText(
                            "Jini Jane",
                            White,
                            16,
                            FontWeight.SemiBold,
                        )
                        AppText(
                            "RSVP News", LightGray, 14, FontWeight.Normal
                        )
                    }
                }

                Spacer(modifier = Modifier.height(15.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                        .background(
                            brush =
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Red,
                                        White
                                    )
                                )
                        )
                        .verticalScroll(rememberScrollState())
                ) {
                    AppText(
                        "Results",
                        PrimaryBlack,
                        18,
                        FontWeight.SemiBold,
                        modifier = Modifier.padding(20.dp)

                    )
                    AppText(
                        stringResource(R.string.sports_article_1),
                        DarkGray,
                        18,
                        FontWeight.Normal,
                        modifier = Modifier.padding(vertical = 10.dp,
                            horizontal = 20.dp)

                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    AppText(
                        stringResource(R.string.sports_article_2),
                        DarkGray,
                        18,
                        FontWeight.Normal,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    AppText(
                        stringResource(R.string.sports_article_3),
                        DarkGray,
                        18,
                        FontWeight.Normal,
                        modifier = Modifier.padding(horizontal = 20.dp)

                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    AppText(
                        stringResource(R.string.sports_article_4),
                        DarkGray,
                        18,
                        FontWeight.Normal,
                        modifier = Modifier.padding(horizontal = 20.dp)

                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    AppText(
                        stringResource(R.string.sports_article_5),
                        DarkGray,
                        18,
                        FontWeight.Normal,
                        modifier = Modifier.padding(horizontal = 20.dp)

                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    AppText(
                        stringResource(R.string.sports_article_6),
                        DarkGray,
                        18,
                        FontWeight.Normal,
                        modifier = Modifier.padding(horizontal = 20.dp)

                    )

                }
            }
        }
    }
}
