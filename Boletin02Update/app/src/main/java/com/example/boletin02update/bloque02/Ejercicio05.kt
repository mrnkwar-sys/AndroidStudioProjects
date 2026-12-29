package com.example.boletin02update.bloque02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CampoTextoVivo(){
    var nombre by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hola, ${nombre.ifBlank { "desconocido" }}"
        )

        TextField(
            value = nombre,
            onValueChange = { nombre = it},
            //Hace que el TextField siempre sea de una sola linea, desplazando el texto horizontalmente cuando este es demasiado largo
            singleLine = true,
            //Label y placeholder no se pueden mostrar simultaneamente
            //El label flotara sobre el campo al recibir foco o contenido, dejando entonces verse el placeholder
            label = { Text("Nombre")},
            placeholder = { Text("Escriba su nombre") }
        )

        Button(
            onClick = {
                nombre = ""
            }
        ) {
            Text("Borrar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CampoTextoVivoPreview(){
    CampoTextoVivo()
}