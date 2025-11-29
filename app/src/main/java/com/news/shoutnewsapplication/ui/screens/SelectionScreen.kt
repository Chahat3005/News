package com.brucode.shoutnewsapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.brucode.mobileui.util.AppText
import com.brucode.shoutnewsapplication.R
import com.brucode.shoutnewsapplication.ui.theme.Black
import com.brucode.shoutnewsapplication.ui.theme.LightPurple
import com.brucode.shoutnewsapplication.ui.theme.PrimaryBlack
import com.brucode.shoutnewsapplication.ui.theme.PrimaryGray
import com.brucode.shoutnewsapplication.ui.theme.Purple
import com.brucode.shoutnewsapplication.ui.theme.White

@Preview
@Composable
fun PreviewSelectionScreen() {
    SelectionScreen(navController = NavHostController(LocalContext.current))
}

@Composable
fun SelectionScreen(
    navController: NavHostController,
    onNextClick: (List<String>) -> Unit = {},
) {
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
        stringResource(R.string.fashion)
    )

    val selectedTopics = remember { mutableStateListOf<String>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color.White, LightPurple)
                )
            )
            .padding(horizontal = 20.dp, vertical = 32.dp),
    ) {
        AppText(
            "Select your favorite topics", PrimaryBlack, 24, FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        AppText(
            "Select some of your favorite topics to let us\nsuggest better news for you.",
            PrimaryGray,
            16,
            FontWeight.Normal,
        )
        Spacer(modifier = Modifier.height(50.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            topics.chunked(2).forEach { rowTopics ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    rowTopics.forEach { topic ->
                        val isSelected = selectedTopics.contains(topic)
                        val topicModifier = if (isSelected) {
                            Modifier.background(
                                brush = Brush.verticalGradient(
                                    listOf(
                                        Black, Purple
                                    )
                                )
                            )
                        } else {
                            Modifier.background(White)
                        }

                        Box(
                            modifier = Modifier
                                .width(150.dp)
                                .height(70.dp)
                                .shadow(
                                    elevation = if (isSelected) 6.dp else 2.dp,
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
                                }, contentAlignment = Alignment.Center
                        ) {
                            Row(
                                modifier = Modifier,
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AppText(
                                    topic,
                                    if (isSelected) White else PrimaryBlack,
                                    16,
                                    FontWeight.Medium,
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

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate("profile_screen"){
                popUpTo(0){inclusive=true}
            } },
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .clip(RoundedCornerShape(14.dp)),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent
            ),
            contentPadding = PaddingValues()
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Black, Purple
                            )
                        )
                    )
                    .fillMaxWidth()
                    .padding(vertical = 12.dp), contentAlignment = Alignment.Center
            ) {
                AppText(
                    "Next",
                    White,
                    16,
                    FontWeight.SemiBold,
                    modifier = Modifier.padding(4.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
