package com.brucode.shoutnewsapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.brucode.mobileui.util.AppText
import com.brucode.shoutnewsapplication.R
import com.brucode.shoutnewsapplication.ui.theme.*

@Composable
fun SignUpScreen(navController: NavHostController) {

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }
    var repeatPassword by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }
    var repeatPasswordVisible by remember { mutableStateOf(false) }

    var usernameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var repeatPasswordError by remember { mutableStateOf<String?>(null) }

    val focusManager = LocalFocusManager.current

    // Validation Functions
    fun validateUsername(value: String) = when {
        value.isEmpty() -> "Username is required"
        value.length < 3 -> "Username must be at least 3 characters"
        value.length > 20 -> "Username must be less than 20 characters"
        !value.matches(Regex("^[a-zA-Z0-9_]+$")) ->
            "Username can only contain letters, numbers, and underscores"
        else -> null
    }

    fun validateEmail(value: String) = when {
        value.isEmpty() -> "Email is required"
        !value.matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) ->
            "Please enter a valid email address"
        else -> null
    }

    fun validatePassword(value: String) = when {
        value.isEmpty() -> "Password is required"
        value.length < 8 -> "Password must be at least 8 characters"
        !value.contains(Regex("[a-z]")) -> "Password must contain a lowercase letter"
        !value.contains(Regex("[A-Z]")) -> "Password must contain an uppercase letter"
        !value.contains(Regex("\\d")) -> "Password must contain a number"
        else -> null
    }

    fun validateRepeatPassword(value: String, original: String) = when {
        value.isEmpty() -> "Please confirm your password"
        value != original -> "Passwords do not match"
        else -> null
    }

    fun isFormValid() =
        usernameError == null && emailError == null &&
                passwordError == null && repeatPasswordError == null &&
                username.isNotEmpty() && email.isNotEmpty() &&
                password.isNotEmpty() && repeatPassword.isNotEmpty()

    fun handleSignUp() {
        usernameError = validateUsername(username)
        emailError = validateEmail(email)
        passwordError = validatePassword(password)
        repeatPasswordError = validateRepeatPassword(repeatPassword, password)

        if (isFormValid()) {
            navController.navigate("selection_screen") {
                popUpTo(0) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFDBEAFE),
                        Color(0xFFE9D5FF),
                        Color(0xFFDBEAFE)
                    )
                )
            )
            .padding(20.dp)
    ) {

        AppText(
            "Welcome to Shout 👋",
            PrimaryBlack,
            24,
            FontWeight.Bold
        )

        Spacer(Modifier.height(10.dp))

        AppText(
            text = "Hello, I guess you are new around here. You can start using the application after sign up.",
            color = PrimaryGray,
            16
        )

        Spacer(Modifier.height(30.dp))

        // Username
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            elevation = CardDefaults.cardElevation(5.dp)
        ) {
            InputField(
                value = username,
                onValueChange = {
                    username = it
//                    usernameError = validateUsername(it)
                },
                placeholder = "Username",
                leadingIcon = Icons.Default.Person,
                error = usernameError,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                )
            )
        }

        Spacer(Modifier.height(16.dp))

        // Email
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            elevation = CardDefaults.cardElevation(5.dp)
        ) {
            InputField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = validateEmail(it)
                },
                placeholder = "Email Address",
                leadingIcon = Icons.Default.Email,
                error = emailError,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                )
            )
        }

        Spacer(Modifier.height(16.dp))

        // Password
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            elevation = CardDefaults.cardElevation(5.dp)
        ) {
            InputField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = validatePassword(it)
                    if (repeatPassword.isNotEmpty()) {
                        repeatPasswordError = validateRepeatPassword(repeatPassword, it)
                    }
                },
                placeholder = "Password",
                leadingIcon = Icons.Default.Lock,
                error = passwordError,
                isPassword = true,
                passwordVisible = passwordVisible,
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Image(
                            painter = if (passwordVisible) painterResource(R.drawable.show)
                            else painterResource(R.drawable.hide),
                            contentDescription = "Toggle Password",
                            modifier = Modifier.size(25.dp),
                            colorFilter = ColorFilter.tint(PrimaryGray)
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                )
            )
        }

        Spacer(Modifier.height(16.dp))

        // Repeat Password
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            elevation = CardDefaults.cardElevation(5.dp)
        ) {
            InputField(
                value = repeatPassword,
                onValueChange = {
                    repeatPassword = it
                    repeatPasswordError = validateRepeatPassword(it, password)
                },
                placeholder = "Repeat Password",
                leadingIcon = Icons.Default.Lock,
                error = repeatPasswordError,
                isPassword = true,
                passwordVisible = repeatPasswordVisible,
                trailingIcon = {
                    IconButton(onClick = { repeatPasswordVisible = !repeatPasswordVisible }) {
                        Image(
                            painter = if (repeatPasswordVisible) painterResource(R.drawable.show)
                            else painterResource(R.drawable.hide),
                            contentDescription = "Toggle Password",
                            modifier = Modifier.size(25.dp),
                            colorFilter = ColorFilter.tint(PrimaryGray)
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                        handleSignUp()
                    }
                )
            )
        }

        Spacer(Modifier.height(24.dp))

        // Sign Up Button
        Button(
            onClick = { handleSignUp() },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Transparent),
            contentPadding = PaddingValues()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Black, Purple)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                AppText(
                    "Sign up",
                    White,
                    16,
                    FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Already have account
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            AppText(
                stringResource(R.string.already_have_an_account),
                LightBlack,
                16,
                FontWeight.Medium
            )
            TextButton(onClick = { navController.navigate("sign_in_screen") }) {
                AppText(
                    stringResource(R.string.sign_in),
                    PrimaryBlack,
                    16,
                    FontWeight.Medium
                )
            }
        }
    }
}


@Composable
fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector,
    trailingIcon: @Composable (() -> Unit)? = null,
    error: String?,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    Column {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { AppText(placeholder, PrimaryGray) },
            leadingIcon = {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = placeholder,
                    tint = PrimaryGray
                )
            },
            trailingIcon = trailingIcon,
            visualTransformation =
                if (isPassword && !passwordVisible) PasswordVisualTransformation()
                else VisualTransformation.None,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            isError = error != null,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            singleLine = true
        )

        if (error != null) {
            AppText(
                error,
                Red,
                12,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}
