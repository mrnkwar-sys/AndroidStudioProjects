package com.example.boletin02update.bloque02

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Contador(){
    //El valor sobrevive a cambios de configuracion (rotaciones de pantalla) y a la muerte del proceso
    var numero by rememberSaveable { mutableStateOf(0) }
    var contexto = LocalContext.current

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
        , verticalArrangement = Arrangement.spacedBy(8.dp)
        , horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = numero.toString()
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                enabled = numero < 10,
                onClick = {
                    numero = (numero + 1).coerceAtMost(10)

                    if (numero == 10){
                        Toast.makeText(contexto, "¡Máximo alcanzado!", Toast.LENGTH_SHORT).show()
                    }
                }
            ) {
                Text("+")
            }

            Button(
                enabled = numero > 0,
                onClick = {
                    numero = (numero - 1).coerceAtLeast(0)
                }
            ) {
                Text("-")
            }

            Button(
                onClick = {
                    numero = 0
                }
            ) {
                Text("Reiniciar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorPreview(){
    Contador()
}