package com.example.boletin02.views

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
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TextoAjustable(){
    var textSize by remember { mutableStateOf(20.sp) }
    val density = LocalDensity.current

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
        , verticalArrangement = Arrangement.spacedBy(16.dp)
        , horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Texto ajustable",
            fontSize = textSize
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    textSize = addFontSize(textSize, 2.sp, density)
                }
            ) {
                Text(
                    text = "Aumentar tamaño"
                )
            }
            Button(
                onClick = {
                    textSize = lessFontSize(textSize, 2.sp, density)
                }
            ) {
                Text(
                    text = "Disminuir tamaño"
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TextoAjustablePreview() {
    TextoAjustable()
}

fun addFontSize(originalSize: TextUnit, increase: TextUnit, density: Density): TextUnit {
    //Para poder usar toPx y toSp, se necesita saber la densidad de pixeles y la escala de fuente configurada en el telefono
    //with(density) permite usar dichos metodos entre las llaves
    val newFontSize = with(density) {
        //toPx pasa de TextUnit a Float
        //Una vez hecho el calculo, se vuelve a pasar TextUnit
        (originalSize.toPx() + increase.toPx()).toSp()
    }

    return newFontSize
}

fun lessFontSize(originalSize: TextUnit, increase: TextUnit, density: Density): TextUnit {
    var newFontSize = 8.sp

    if (originalSize > 8.sp) {
        newFontSize = with(density) {
            (originalSize.toPx() - increase.toPx()).toSp()
        }
    }

    return newFontSize
}