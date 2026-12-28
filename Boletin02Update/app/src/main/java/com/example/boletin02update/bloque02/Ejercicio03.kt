package com.example.boletin02update.bloque02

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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Cita (
    val texto: String,
    val autor: String,
    val color: Color
)

@Composable
fun CitasAleatorias(){
    val listaCitas = listOf(
        Cita("Vivir es descender a lo largo de los días por una sima de relámpagos y recuerdos", "Manuel Álvarez Ortega", Color(0xFFE3F2FD)),
        Cita("Europa hoy es cristiana solo de nombre; en realidad adora a Mamón", "Virchand Gandhi", Color(0xFFE8F5E9)),
        Cita("No hay lengua como la irlandesa para calmar y apaciguar", "John Millington Synge", Color(0xFFFFF3E0)),
        Cita("Será mejor que rías mientras haces tu punto, o de lo contrario será muy largo", "Shel Silverstein", Color(0xFFF3E5F5)),
        Cita("La innovación es lo que distingue a un líder de los demás", "Steve Jobs", Color(0xFFFCE4EC)),
        Cita("Toda obra de arte es un crimen sin compromiso", "Theodor Adorno", Color(0xFFEFEBE9))
    )

    var indiceFrase by rememberSaveable { mutableIntStateOf(listaCitas.indices.random()) }
    var fraseSeleccionada = listaCitas[indiceFrase]

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(fraseSeleccionada.color)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "'${fraseSeleccionada.texto}'",
            style = MaterialTheme.typography.titleMedium,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            color = Color.Black
        )

        Text(
            text = "— ${fraseSeleccionada.autor}",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = Color.Gray
        )

        Button(
            onClick = {
                //El do-while elimina la posibilidad de que la misma frase vuelva a aparecer al pulsar el boton
                var nuevoIndice: Int
                //El bucle se repite hasta que el nuevo indice sea distinto al actual
                do {
                    nuevoIndice = listaCitas.indices.random()
                } while (nuevoIndice == indiceFrase)

                indiceFrase = nuevoIndice

                //Otra forma de hacerlo
                //citas.indices devuelve un rango con todos los indices de la lista
                //.filter{ it != indiceFrase } recorre el rango y crea una nueva lista unicamente con los indices que cumplan la condicion
                //it representa al numero que se esta comprobando
                //.random() elige un elemento al azar de esa lista ya filtrada
                //indice = listaCitas.indices.filter{ it != indiceFrase }.random()
            }
        ) {
            Text("Mostrar otra")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CitasAleatoriasPreview(){
    CitasAleatorias()
}