package com.example.ejemplonav.ui.theme.views

import android.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun DetalleLista(navController: NavController, texto: String = "Detalle sin texto enviado"){
    Column () {
        Text(text = texto)

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Volver")
        }
    }
}