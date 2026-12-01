package com.example.ejemplonav.ui.theme.views

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun Lista(navController: NavController) {
    var textoInput by remember { mutableStateOf("") }

    Column() {
        Text("Primero")

        OutlinedTextField(
            label = {
                Text("Escribe lo que quieras")
            } ,
            value = textoInput, onValueChange = {
                textoInput = it
            }
        )
        Button(
            onClick = {
                navController.navigate("detalleLista/$textoInput")
            }
        ) {
            Text("Ir a detalle")
        }
    }
}