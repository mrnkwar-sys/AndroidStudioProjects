package com.example.boletin02.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Cita(
    val texto: String,
    val autor: String,
    val colorFondo: Color
)

@Composable
fun CitaDelDia(){
    val listaCitas = remember {
        listOf(
            Cita(
                texto = "Vivir no es esperar a que pase la lluvia, sino aprender a bailar descalzo sobre los charcos",
                autor = "Un poeta errante",
                colorFondo = Color(0xFFE3F2FD)
            ),
            Cita(
                texto = "La mayor revolución no es la que cambia gobiernos, sino la que cambia formas de pensar",
                autor = "Un sabio del pueblo",
                colorFondo = Color(0xFFE8F5E9)
            ),
            Cita(
                texto = "El éxito no llega cuando estás listo; llega cuando decides empezar sin estarlo",
                autor = "Un viejo maestro",
                colorFondo = Color(0xFFFFF3E0)
            ),
            Cita(
                texto = "La cima de la montaña es dulce para quien recuerda cada paso que dio para llegar",
                autor = "Un pastor de montaña",
                colorFondo = Color(0xFFF3E5F5)
            ),
            Cita(
                texto = "La justicia sin compasión es crueldad; la compasión sin justicia es debilidad",
                autor = "Una vieja maestra",
                colorFondo = Color(0xFFFCE4EC)
            ),
            Cita(
                texto = "Mi dieta está funcionando: ya perdí la cuenta de cuántas veces la empecé",
                autor = "Anónimo",
                colorFondo = Color(0xFFEFEBE9)
            )
        )
    }

    var fraseAleatoria by remember { mutableStateOf(listaCitas.random()) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(fraseAleatoria.colorFondo)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "'${fraseAleatoria.texto}'",
            style = MaterialTheme.typography.titleMedium,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            color = Color.Black
        )
        Button(
            onClick = {
                fraseAleatoria = listaCitas.random()
            }
        ) {
            Text("Mostrar otra")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CitaDelDiaPreview() {
    CitaDelDia()
}