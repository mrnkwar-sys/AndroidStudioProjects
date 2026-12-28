package com.example.boletin02update.bloque02

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class OpcionColor(
    val nombre: String,
    val color: Color
)

@Composable
fun CambiadorColor(){
    val listaColores = listOf(
        OpcionColor("Rojo", Color.Red),
        OpcionColor("Gris", Color.Gray),
        OpcionColor("Negro", Color.Black),
        OpcionColor("Amarillo", Color.Yellow),
        OpcionColor("Azul", Color.Blue),
        OpcionColor("Cyan", Color.Cyan),
        OpcionColor("Verde", Color.Green),
        OpcionColor("Magenta", Color.Magenta),
        OpcionColor("Gris oscuro", Color.DarkGray)
    )

    var indiceColor by rememberSaveable { mutableIntStateOf(listaColores.indices.random()) }
    var colorSeleccionado = listaColores[indiceColor]

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(colorSeleccionado.color)
        )

        Text(
            text = "${colorSeleccionado.nombre}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Button(
            onClick = {
                var nuevoIndice: Int

                do {
                    nuevoIndice = listaColores.indices.random()
                } while (nuevoIndice == indiceColor)

                indiceColor = nuevoIndice
            }
        ) {
            Text("Cambiar color")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CambiadorColorPreview(){
    CambiadorColor()
}