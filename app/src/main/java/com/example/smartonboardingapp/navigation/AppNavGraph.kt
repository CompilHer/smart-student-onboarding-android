package com.example.smartonboardingapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.smartonboardingapp.ui.screens.*

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("dashboard") {
            DashboardScreen(navController)
        }

        composable("stage_detail") {
            StageDetailScreen(navController)
        }

        composable("chat") {
            ChatScreen(navController)
        }
    }
}