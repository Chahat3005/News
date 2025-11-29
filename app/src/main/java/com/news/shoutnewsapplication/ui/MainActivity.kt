package com.brucode.shoutnewsapplication.ui

import VerificationCodeScreen
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.brucode.shoutnewsapplication.data.navigationItems
import com.brucode.shoutnewsapplication.ui.screens.ArticleScreen
import com.brucode.shoutnewsapplication.ui.screens.BookmarkScreen
import com.brucode.shoutnewsapplication.ui.screens.BrowseScreen
import com.brucode.shoutnewsapplication.ui.screens.CategoriesScreen
import com.brucode.shoutnewsapplication.ui.screens.ChangePasswordScreen
import com.brucode.shoutnewsapplication.ui.screens.ForgotPasswordScreen
import com.brucode.shoutnewsapplication.ui.screens.LanguageChangeScreen
import com.brucode.shoutnewsapplication.ui.screens.OnboardingScreen
import com.brucode.shoutnewsapplication.ui.screens.PrivacyScreen
import com.brucode.shoutnewsapplication.ui.screens.ProfileDestinations
import com.brucode.shoutnewsapplication.ui.screens.ProfileScreen
import com.brucode.shoutnewsapplication.ui.screens.ResetPasswordScreen
import com.brucode.shoutnewsapplication.ui.screens.SelectionScreen
import com.brucode.shoutnewsapplication.ui.screens.SignInScreen
import com.brucode.shoutnewsapplication.ui.screens.SignUpScreen
import com.brucode.shoutnewsapplication.ui.screens.SplashScreen
import com.brucode.shoutnewsapplication.ui.screens.SportsArticleScreen
import com.brucode.shoutnewsapplication.ui.screens.StartScreen
import com.brucode.shoutnewsapplication.ui.screens.TermsAndConditionScreen
import com.brucode.shoutnewsapplication.ui.theme.PrimaryGray
import com.brucode.shoutnewsapplication.ui.theme.Purple

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            FruitBasketApp()
        }
    }
}


@Composable
fun FruitBasketApp() {
    fun Context.findActivity(): ComponentActivity? = when (this) {
        is ComponentActivity -> this
        is android.content.ContextWrapper -> baseContext.findActivity()
        else -> null
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val context = LocalContext.current
    val activity = context.findActivity()

    BackHandler {
        val bottomNavRoutes = listOf(
            Routes.BrowseScreen.routes,
            Routes.CategoriesScreen.routes,
            Routes.BookmarkScreen.routes,
            Routes.ProfileScreen.routes
        )

        if (currentRoute in bottomNavRoutes && currentRoute != Routes.BrowseScreen.routes) {
            navController.navigate(Routes.BrowseScreen.routes) {
                launchSingleTop = true
                popUpTo(Routes.BrowseScreen.routes) { inclusive = true }
            }
        } else if (currentRoute == Routes.BrowseScreen.routes) {
            activity?.finish()
        } else {
            navController.popBackStack()
        }
    }

    Scaffold(
        bottomBar = {
            if (currentRoute in listOf(
                    Routes.BrowseScreen.routes,
                    Routes.CategoriesScreen.routes,
                    Routes.BookmarkScreen.routes,
                    Routes.ProfileScreen.routes
                )
            ) {
                BottomNavigationBar(navController)
            }
        }) { padding ->
        NavigationGraph(navController, Modifier.padding(padding))
    }
}

@Composable
fun NavigationGraph(navController: NavHostController, modifier: Modifier = Modifier) {

    NavHost(
        navController = navController,
        startDestination = Routes.SplashScreen.routes,
        modifier = modifier
    ) {

        composable(Routes.SplashScreen.routes) { SplashScreen(navController) }
        composable(Routes.OnboardingScreen.routes) { OnboardingScreen(navController) }
        composable(Routes.StartScreen.routes) { StartScreen(navController) }
        composable(Routes.SignInScreen.routes) { SignInScreen(navController) }
        composable(Routes.ForgotPasswordScreen.routes) { ForgotPasswordScreen(navController) }
        composable(Routes.SignUpScreen.routes) { SignUpScreen(navController) }
        composable(Routes.VerificationScreen.routes) { VerificationCodeScreen(navController) }
        composable(Routes.ResetPasswordScreen.routes) { ResetPasswordScreen(navController) }
        composable(Routes.SelectionScreen.routes) { SelectionScreen(navController) }
        composable(Routes.LanguageChangeScreen.routes) { LanguageChangeScreen(navController) }
        composable(Routes.ArticleDetailScreen.routes) { ArticleScreen(navController) }
        composable(Routes.SportsDetailScreen.routes) { SportsArticleScreen(navController) }

        // BOTTOM NAV SCREENS
        composable(Routes.BrowseScreen.routes) { BrowseScreen(navController) }
        composable(Routes.CategoriesScreen.routes) { CategoriesScreen(navController) }
        composable(Routes.BookmarkScreen.routes) { BookmarkScreen(navController) }
        composable(Routes.ProfileScreen.routes) { ProfileScreen(navController) }

        // PROFILE SUB-SCREENS
        composable(ProfileDestinations.LANGUAGE_SCREEN) { LanguageChangeScreen(navController) }
        composable(ProfileDestinations.CHANGE_PASSWORD_SCREEN) { ChangePasswordScreen(navController) }
        composable(ProfileDestinations.PRIVACY_SCREEN) { PrivacyScreen(navController) }
        composable(ProfileDestinations.TERMS_CONDITIONS_SCREEN) {
            TermsAndConditionScreen(
                navController
            )
        }
    }
}


@Composable
fun BottomNavigationBar(navController: NavHostController) {

    val items = navigationItems
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    NavigationBar(
        containerColor = Color.White
    ) {

        items.forEach { item ->

            val isSelected = currentRoute == item.route

            NavigationBarItem(
                selected = isSelected, onClick = {
                navController.navigate(item.route) {
                    popUpTo(Routes.BrowseScreen.routes) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            }, icon = {
                Image(
                    painter = painterResource(item.icon),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    colorFilter = if (isSelected) ColorFilter.tint(Purple)
                    else ColorFilter.tint(PrimaryGray)
                )
            }, colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color.Transparent
            )
            )

        }
    }
}




