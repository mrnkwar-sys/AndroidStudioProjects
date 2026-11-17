package com.example.boletin02.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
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

var listaColores = listOf(
    Color.Black,
    Color.Red,
    Color.Magenta,
    Color.Green,
    Color.Blue
)
@Composable
fun CambiarColor(){
    var colorBox: Color by remember { mutableStateOf(Color.Gray) }
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(color = colorBox)
        )
        Button(
            onClick = {
                colorBox = listaColores.random()
            }
        ) {
            Text(text = "Cambiar color")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CambiarColorPreview() {
    CambiarColor()
}
