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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.brucode.mobileui.util.AppText
import com.brucode.shoutnewsapplication.ProfileItems
import com.brucode.shoutnewsapplication.R
import com.brucode.shoutnewsapplication.ui.theme.Black
import com.brucode.shoutnewsapplication.ui.theme.DarkGray
import com.brucode.shoutnewsapplication.ui.theme.DarkPurple
import com.brucode.shoutnewsapplication.ui.theme.LightPurple
import com.brucode.shoutnewsapplication.ui.theme.PrimaryBlack
import com.brucode.shoutnewsapplication.ui.theme.PrimaryGray
import com.brucode.shoutnewsapplication.ui.theme.Red
import com.brucode.shoutnewsapplication.ui.theme.White

object ProfileDestinations {
    const val LANGUAGE_SCREEN = "language_screen"
    const val CHANGE_PASSWORD_SCREEN = "change_password_screen"
    const val PRIVACY_SCREEN = "privacy_screen"
    const val TERMS_CONDITIONS_SCREEN = "terms_conditions_screen"
    const val SIGN_IN_SCREEN = "sign_in_screen"
}

@Composable
fun ProfileScreen(navController: NavHostController) {
    var isChecked by remember { mutableStateOf(true) }

    val profileItems = listOf(
        "Language",
        "Change Password",
        "Privacy",
        "Terms & Conditions"
    )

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
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppText(
                "Profile",
                PrimaryBlack,
                24,
                FontWeight.SemiBold
            )

            Image(
                painter = painterResource(R.drawable.save),
                contentDescription = "Save Icon",
                modifier = Modifier.size(24.dp)
                    .clickable(onClick = {
                        navController.navigate("bookmark_screen"){
                            popUpTo(0){inclusive=true}
                        }
                    })
            )
        }

        Spacer(modifier = Modifier.height(30.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.profile_icon),
                contentDescription = "User Profile Picture",
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(20.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                AppText(
                    "Ilsa Faust",
                    PrimaryBlack,
                    18,
                    FontWeight.SemiBold
                )
                AppText(
                    "Mission@gmail.com",
                    PrimaryGray,
                    14,
                    FontWeight.Normal
                )
            }
        }
        Spacer(modifier = Modifier.height(30.dp))


        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                elevation = CardDefaults.cardElevation(5.dp),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    AppText("Notifications", DarkGray, 16, FontWeight.SemiBold)
                    Switch(
                        checked = isChecked,
                        onCheckedChange = { isChecked = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = White,
                            uncheckedThumbColor = Black,
                            checkedTrackColor = DarkPurple,
                            uncheckedTrackColor = Color.LightGray
                        )
                    )
                }
            }


            profileItems.forEach { item ->
                ProfileItem(
                    title = item,
                    onClick = {
                        when (item) {
                            "Language" -> navController.navigate(ProfileDestinations.LANGUAGE_SCREEN)
                            "Change Password" -> navController.navigate(ProfileDestinations.CHANGE_PASSWORD_SCREEN)
                            "Privacy" -> navController.navigate(ProfileDestinations.PRIVACY_SCREEN)
                            "Terms & Conditions" -> navController.navigate(ProfileDestinations.TERMS_CONDITIONS_SCREEN)
                            {
                                popUpTo(0){inclusive=true}
                            }}
                    }
                )
            }
        }


        Spacer(modifier = Modifier.weight(1f))


        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {

                    navController.navigate(ProfileDestinations.SIGN_IN_SCREEN) {
                        popUpTo(0)
                    }
                },
            shape = RoundedCornerShape(14.dp),
            elevation = CardDefaults.cardElevation(5.dp),
            colors = CardDefaults.cardColors(containerColor = Red)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                AppText("Sign Out", White, 16, FontWeight.SemiBold)
                Image(
                    painter = painterResource(R.drawable.sign_out),
                    contentDescription = "Sign Out Icon",
                    modifier = Modifier.size(24.dp),
                    colorFilter = ColorFilter.tint(White)
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun ProfileItem(title: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(5.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            AppText(title, DarkGray, 16, FontWeight.SemiBold)
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = DarkGray
            )
        }
    }
}
