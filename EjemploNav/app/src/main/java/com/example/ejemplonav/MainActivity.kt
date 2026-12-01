package com.example.ejemplonav

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.ejemplonav.ui.theme.EjemploNavTheme
import com.example.ejemplonav.ui.theme.views.DetalleLista
import com.example.ejemplonav.ui.theme.views.Lista
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController();
            EjemploNavTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "Lista",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("lista") { Lista(navController) }
                        composable("detalleLista/{texto}") { backStackEntry ->
                            val texto = backStackEntry.arguments?.getString("texto")
                            if (texto == null){
                                Toast.makeText(this@MainActivity, "No se ha recibido un texto",
                                    Toast.LENGTH_SHORT).show()
                            } else {
                                DetalleLista(navController, texto = texto)
                            }
                        }
                        /* .Gráfico de navegación. */
                    }

                }
            }
        }
    }
}