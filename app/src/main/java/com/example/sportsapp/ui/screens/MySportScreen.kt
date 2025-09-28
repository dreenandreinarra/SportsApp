package com.example.sportsapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun MySportsScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Choose a Sport:", fontSize = 20.sp)

        Button(onClick = { navController.navigate("football") }) {
            Text("⚽ Football")
        }

        Button(onClick = { navController.navigate("basketball") }) {
            Text("🏀 Basketball")
        }
    }
}
