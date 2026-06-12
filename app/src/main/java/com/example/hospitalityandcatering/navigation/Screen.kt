package com.example.hospitalityandcatering.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgotpassword")
    object Home : Screen("home")
    object ServiceDetail : Screen("serviceDetail/{title}") {
        fun createRoute(title: String) = "serviceDetail/$title"
    }
}
