package com.example.boletin02.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

var listaFrases = listOf(
    "Le resultó difícil reconocer su propia locura",
    "Las lágrimas de un payaso hacen que mi lápiz labial se corra, pero mi gorro de ducha sigue intacto",
    "Estoy confundido: cuando la gente me pregunta qué pasa y señalo, se quejan",
    "Abrió su tercera botella de vino de la noche",
    "Cuando no hay nadie alrededor, los árboles cotillean sobre las personas que han caminado bajo ellos",
    "Ella no vio ninguna ironía en pedirme que cambiara, sino en querer que la aceptara tal como es"
)

@Composable
fun FrasesAleatorias(){
    var frase by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = frase
        )
        Button(
            onClick = {
                frase = listaFrases.random()
            }
        ) {
            Text("Nueva Frase")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FrasesAleatoriasPreview() {
    FrasesAleatorias()
}