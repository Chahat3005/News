package com.brucode.shoutnewsapplication.ui.screens

import android.util.Patterns
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.brucode.mobileui.util.AppText
import com.brucode.shoutnewsapplication.R
import com.brucode.shoutnewsapplication.ui.theme.Black
import com.brucode.shoutnewsapplication.ui.theme.LightBlack
import com.brucode.shoutnewsapplication.ui.theme.LightPurple
import com.brucode.shoutnewsapplication.ui.theme.PrimaryBlack
import com.brucode.shoutnewsapplication.ui.theme.PrimaryGray
import com.brucode.shoutnewsapplication.ui.theme.Purple
import com.brucode.shoutnewsapplication.ui.theme.White

@Preview
@Composable
fun PreviewForgotPasswordScreen() {
    val navController = NavHostController(LocalContext.current)
    ForgotPasswordScreen(navController)
}

@Composable
fun ForgotPasswordScreen(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf<String?>(null) }

    fun validateEmail(): Boolean {
        emailError = if (email.isBlank()) {
            "Email cannot be empty"
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            "Please enter a valid email address"
        } else {
            null
        }
        return emailError == null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        White, LightPurple
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            AppText(
                "Forgot Password \uD83E\uDD14", PrimaryBlack, 24, FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(10.dp))

            AppText(
                "We need your email address so we can send\nyou the password reset code.",
                PrimaryGray,
                16,
                FontWeight.Normal
            )

            Spacer(modifier = Modifier.height(40.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = null
                },
                modifier = Modifier
                    .fillMaxWidth(),
                placeholder = {
                    AppText(
                        stringResource(R.string.email_address),
                        PrimaryGray,
                        16,
                        FontWeight.Medium
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.MailOutline,
                        contentDescription = null,
                        tint = PrimaryGray
                    )
                },
                shape = RoundedCornerShape(14.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Done, keyboardType = KeyboardType.Email
                ),
                isError = emailError != null,
                supportingText = {
                    if (emailError != null) {
                        Text(
                            text = emailError!!,
                            color = MaterialTheme.colorScheme.error,
                            fontSize = 12.sp
                        )
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = PrimaryBlack,
                    unfocusedTextColor = PrimaryBlack,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White,
                    cursorColor = Black,
                    focusedLeadingIconColor = PrimaryBlack,
                    unfocusedLeadingIconColor = PrimaryGray,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    errorBorderColor = MaterialTheme.colorScheme.error // Show red border on error
                )
            )


            Spacer(modifier = Modifier.weight(1f)) // Pushes content below to the bottom

            Button(
                onClick = {
                    if (validateEmail()) {
                        navController.navigate("verification_screen"){
                            popUpTo(0){inclusive=true}
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),
                contentPadding = PaddingValues()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Black, Purple
                                )
                            ),
                            shape = RoundedCornerShape(14.dp) // Apply shape to background
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    AppText(
                        stringResource(R.string.next),
                        White,
                        16,
                        FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                AppText(
                    stringResource(R.string.remember_the_password),
                    LightBlack,
                    16,
                    FontWeight.Medium
                )
                TextButton(onClick = { navController.navigate("sign_in_screen") }) {
                    AppText(
                        stringResource(R.string.try_again), PrimaryBlack, 16, FontWeight.Medium
                    )
                }
            }
        }
    }
}
