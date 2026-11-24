package com.example.boletin02update.bloque01

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Estilos(){
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {

                },
                modifier = Modifier
                    .weight(1f)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color.Green, Color.Cyan)
                        ),
                        shape = ButtonDefaults.shape
                    ),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            ) {
                Text(
                    text = "Píldora",
                    color = Color.Black
                )
            }
            Button(
                onClick = {

                },
                colors = ButtonDefaults.buttonColors(

                ),
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = "Borde"
                )
            }
            Button(
                onClick = {

                },
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = "Icono"
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EstilosPreview(){
    Estilos()
}