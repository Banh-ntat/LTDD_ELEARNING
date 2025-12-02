package com.example.weather.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun MainScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { navController.navigate("simple") }, modifier = Modifier.padding(8.dp)) {
            Text("Simple")
        }
        Button(onClick = { navController.navigate("complex") }, modifier = Modifier.padding(8.dp)) {
            Text("Complex")
        }
    }
}
