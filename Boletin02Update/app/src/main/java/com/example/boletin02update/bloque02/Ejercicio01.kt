package com.example.boletin02update.bloque02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
fun PrimeraInteraccion(){
    var texto by remember { mutableStateOf("¡Hola, desconocido!") }
    val saludo = "¡Hola, desconocido!"
    val presionado = "¡Has presionado el botón!"

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(texto)

        Button(
            onClick = {
                texto = if (texto == saludo) presionado else saludo
            }
        ) {
            Text("Púlsame")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PrimeraInteraccionPreview(){
    PrimeraInteraccion()
}