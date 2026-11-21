package com.example.boletin02.views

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
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Contador(){
    var numero by remember { mutableStateOf(0) }
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = numero.toString()
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    if (numero < 10) {
                        numero++
                    }
                    if (numero == 10) {
                        Toast.makeText(context, "¡Máximo alcanzado!", Toast.LENGTH_SHORT).show()
                    }
                }
            ) {
                Text(text = "+")
            }
            Button(
                onClick = {
                    if (numero in 1..10) {
                        numero--
                    }
                    if (numero == 0){
                        Toast.makeText(context, "¡Mínimo alcanzado!", Toast.LENGTH_SHORT).show()
                    }
                }
            ) {
                Text(text = "-")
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
fun ContadorPreview() {
    Contador()
}