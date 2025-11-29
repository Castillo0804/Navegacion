package castillo.manuel.navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import castillo.manuel.navegacion.ui.detalle.DetailScreen
import castillo.manuel.navegacion.ui.screens.PantallaPrincipal
import castillo.manuel.navegacion.ui.theme.NavegacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacionTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "main") {
                    composable("main") { PantallaPrincipal(navController) }
                    composable("detail") { DetailScreen() }
                }
            }
        }
    }
}