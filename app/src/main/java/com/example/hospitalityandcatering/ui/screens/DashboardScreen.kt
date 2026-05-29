package com.example.hospitalityandcatering.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavHostController) {
    val menuItems = listOf("Breakfast Catering", "Lunch Buffet", "Corporate Dinner", "Wedding Services")

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Hospitality Dashboard") })
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            Text(
                text = "Our Catering Services",
                fontSize = 20.sp,
                modifier = Modifier.padding(16.dp)
            )
            
            LazyColumn {
                items(menuItems) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(8.dp),
                        onClick = { /* Navigate to details */ }
                    ) {
                        Box(modifier = Modifier.padding(16.dp)) {
                            Text(text = item)
                        }
                    }
                }
            }
        }
    }
}
