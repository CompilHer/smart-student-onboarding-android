package com.example.smartonboardingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.smartonboardingapp.navigation.AppNavGraph
import com.example.smartonboardingapp.ui.theme.SmartOnboardingAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SmartOnboardingAppTheme {
                AppNavGraph()
            }
        }
    }
}