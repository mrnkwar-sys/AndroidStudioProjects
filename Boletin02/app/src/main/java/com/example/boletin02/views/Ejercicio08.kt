package com.example.boletin02.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AlternadorTema(){
    var modoOscuro by remember { mutableStateOf(false) }

    //Dependiendo de si modoOscuro es igual a False/True, se establece un color oscuro/claro para el texto y fondo
    val colorFondo = if (modoOscuro) Color.Black else Color.White
    val colorTexto = if (modoOscuro) Color.White else Color.Black

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (modoOscuro) "Modo Oscuro" else "Modo Claro",
            color = colorTexto,
            style = MaterialTheme.typography.headlineSmall
        )
        Switch(
            checked = modoOscuro,
            //Calcula el contrario de modoOscuro, guarda ese valor en nuevoEstado y se lo asigna a modoOscuro
            //Sin el codigo de las llaves, el switch ni siquiera se moveria
            onCheckedChange = { nuevoEstado ->
                modoOscuro = nuevoEstado
                //Es lo mismo que onCheckedChange { modoOscuro = !modoOscuro}
            }
        )
    }

}

@Preview(showBackground = true)
@Composable
fun AlternadorTemaPreview() {
    AlternadorTema()
}