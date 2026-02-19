package com.example.smartonboardingapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.smartonboardingapp.ui.auth.LoginScreen
import com.example.smartonboardingapp.ui.auth.SignupScreen
import com.example.smartonboardingapp.ui.screens.*

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                onLoginClick = {
                    navController.navigate("dashboard")
                },
                onSignupClick = {
                    navController.navigate("signup")
                }
            )
        }

        composable("signup") {
            SignupScreen(
                onSignupSubmit = {
                    navController.navigate("dashboard")
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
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
