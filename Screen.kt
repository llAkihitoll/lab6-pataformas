package com.example.lab6

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Details : Screen("details/{photoId}") {
        fun createRoute(photoId: String) = "details/$photoId"
    }
    object Profile : Screen("profile")
}
