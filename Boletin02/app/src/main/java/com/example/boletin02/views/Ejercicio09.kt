package com.example.boletin02.views

import android.media.Image
import android.widget.Button
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.boletin02.R

@Composable
fun GaleriaSimple(){
    var galeria = listOf(
        R.drawable.smiski,
        R.drawable.confused_cat,
        R.drawable.monkey_plush,
        R.drawable.chairoikoguma,
        R.drawable.dibujo_halloween,
        R.drawable.usagi_successful
    )

    var indice by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            //Toma como fuente la imagen de galeria situada en el indice
            painter = painterResource(galeria[indice]),
            contentDescription = "Imagen de la galeria $indice",
            modifier = Modifier.size(100.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    //Resta valor al indice salvo cuando este es igual a 0
                    //Entonces, le da el valor del ultimo indice de la lista
                    if (indice > 0){
                        indice--
                    } else {
                        indice = galeria.size - 1
                    }
                }
            ) {
                Text("Anterior")
            }
            Button(
                //Suma valor al indice salvo cuando este es igual al ultimo indice la lista
                //Entonces, lo igual al valor 0 (el primer indice)
                onClick = {
                    if (indice < galeria.size - 1){
                        indice++
                    } else {
                        indice = 0
                    }
                }
            ) {
                Text("Siguiente")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GaleriaSimplePreview() {
    GaleriaSimple()
}