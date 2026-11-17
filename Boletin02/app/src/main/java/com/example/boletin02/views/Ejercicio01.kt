package com.example.boletin02.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SaludoScreen(){
    //Cuando el valor "¡Hola, desconocido!" cambie, Compose sabe que debe redibujar los componentes que lo leen
    var texto by remember { mutableStateOf("¡Hola, desconocido!") }
    Column(
        modifier = Modifier
            //Hace que la columna ocupe todo el ancho y alto disponibles en la pantalla
            .fillMaxSize()
            .padding(16.dp),
        //Centra horizontalmente todos los elementos
        horizontalAlignment = Alignment.CenterHorizontally,
        //Centra verticalmente, dejando una separacion de 16.dp entre los elementos
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text(
            //Muestra en pantalla el contenido del texto mutable
            text = texto,
            style = MaterialTheme.typography.headlineSmall
        )

        Button(
            onClick = {
                //Cambia el valor de texto
                texto = "¡Has presionado el botón!"
            }
        ) {
            Text("Presionar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SaludoScreenPreview() {
    SaludoScreen()
}