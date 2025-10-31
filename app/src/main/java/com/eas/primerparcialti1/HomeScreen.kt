package com.eas.primerparcialti1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Pantalla Principal")
        Button(onClick = {
            // Navega a la pantalla de detalles pasándole un argumento
            navController.navigate("detail/123")
        }) {
            Text("Ir a Detalles")
        }

        // Botón para ir al perfil
        Button(onClick = {
            navController.navigate("profile")
        }) {
            Text("Ver Perfil")
        }

        // Botón para ir al perfil
        Button(onClick = {

        }) {
            Text("Ir a registro")
        }
    }
}
