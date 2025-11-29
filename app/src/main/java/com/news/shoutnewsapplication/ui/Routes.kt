package com.brucode.shoutnewsapplication.ui

sealed class Routes(val routes: String){
    object SplashScreen : Routes("splash_screen")
    object OnboardingScreen : Routes("onboarding_screen")
    object StartScreen : Routes("start_screen")
    object SignInScreen : Routes("sign_in_screen")
    object ForgotPasswordScreen : Routes("forgot_password_screen")
    object  SignUpScreen : Routes("sign_up_screen")
    object VerificationScreen : Routes("verification_screen")
    object ResetPasswordScreen : Routes("reset_password_screen")
    object SelectionScreen : Routes("selection_screen")
    object LanguageChangeScreen : Routes("language_change_screen")
    object ChangePasswordScreen : Routes("change_password_screen")
    object BookmarkScreen : Routes("bookmark_screen")
    object ProfileScreen : Routes("profile_screen")
    object PrivacyScreen : Routes("privacy_screen")
    object TermsScreen : Routes("terms_screen")
    object CategoriesScreen : Routes("categories_screen")
    object ArticleDetailScreen : Routes("article_detail_screen")
    object SportsDetailScreen : Routes("sports_detail_screen")
    object BrowseScreen : Routes("browse_screen")


}