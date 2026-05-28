package com.example.hospitalityandcatering

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.hospitalityandcatering.ui.theme.HospitalityAndCateringTheme
import navigation.MediaHubNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HospitalityAndCateringTheme {
                val navController = rememberNavController()
                MediaHubNavGraph(navController = navController)
            }
        }
    }
}