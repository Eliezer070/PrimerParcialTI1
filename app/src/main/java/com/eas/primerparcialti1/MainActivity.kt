package com.eas.primerparcialti1
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.eas.primerparcialti1.ui.theme.PrimerParcialTI1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrimerParcialTI1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController() // 1. Crear el NavController. [1]

    NavHost(
        navController = navController,
        startDestination = "home" // 2. Definir la pantalla inicial.
    ) {
        // 3. Definir las rutas y sus composables asociados.
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable(
            route = "detail/{itemId}", // Ruta con un argumento obligatorio.
            arguments = listOf(navArgument("itemId") { type = NavType.StringType })
        ) { backStackEntry ->
            // Recuperamos el argumento
            val itemId = backStackEntry.arguments?.getString("itemId")
            DetailScreen(navController = navController, itemId = itemId)
        }

        composable("profile") {
            ProfileScreen(navController = navController)
        }

    }

}
