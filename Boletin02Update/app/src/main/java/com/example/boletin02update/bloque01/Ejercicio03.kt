package com.example.boletin02update.bloque01

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun LayoutFlexible(){
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",
            modifier = Modifier.weight(1f)
        )
        Button(
            onClick = {

            },
            //modifier = Modifier.weight(2f)
            //El botón es el que pasa a ocupar el 66% del espacio disponible del Row
        ) {
            Text("Botón")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LayoutFlexiblePreview(){
    LayoutFlexible()
}