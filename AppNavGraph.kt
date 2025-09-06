package com.example.lab6

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.Details.route) { backStackEntry ->
            val photoId = backStackEntry.arguments?.getString("photoId").orEmpty()
            DetailsScreen(photoId)
        }
        composable(Screen.Profile.route) { ProfileScreen() }
    }
}
