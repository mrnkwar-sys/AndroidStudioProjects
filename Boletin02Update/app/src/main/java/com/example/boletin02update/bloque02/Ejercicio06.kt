package com.example.boletin02update.bloque02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TextoAjustable(){
    //Apuntes -> Variables/remember para ver diferencia entre remember y rememberSaveable
    var tamano by remember { mutableFloatStateOf(20f) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Texto Ajustable",
            //.sp permite convertir un valor Float en TextUnit
            fontSize = tamano.sp
        )

        Text(
            //Muestra el numero sin decimal alguno
            text = "Valor actual: ${tamano.toInt()}",
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    tamano = (tamano + 2f).coerceAtMost(48f)
                },
                //Inhabilita el boton cuando alcance el maximo valor
                enabled = tamano.toInt() != 48
            ) {
                Text("Aumentar")
            }

            Button(
                onClick = {
                    tamano = (tamano - 2f).coerceAtLeast(12f)
                },
                //Inhabilita el boton cuando alcance el valor minimo
                enabled = tamano.toInt() != 12
            ) {
                Text("Disminuir")
            }
        }

        Slider(
            value = tamano,
            onValueChange = {tamano = it},
            valueRange = 12f..48f,
            //Permite al usuario ir aumentando o disminuyendo de 2 en 2
            steps = (48 - 12) / 2 - 1
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TextoAjustablePreview(){
    TextoAjustable()
}