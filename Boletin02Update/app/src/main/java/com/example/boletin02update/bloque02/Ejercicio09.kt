package com.example.boletin02update.bloque02

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.boletin02update.R

@Composable
fun CarruselImagenes(){
    var galeria = listOf(
        R.drawable.smiski,
        R.drawable.pudding,
        R.drawable.rilakkuma_bag,
        R.drawable.mint_rilakkuma,
        R.drawable.usagi_successful
    )
    var indice by rememberSaveable { mutableIntStateOf(3) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier.size(150.dp),
            painter = painterResource(galeria[indice]),
            contentDescription = null,
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    //En el caso de que se pulse en el indice 0, el valor resultande de indice-1 seria -1
                    //Cuando tenemos un valor negativo, .mod() le suma ese valor al divisor
                    //Entonces, como resultado tendriamos 5+(-1) = 4 (el ultimo indice)
                    //De esta manera el resultado siempre es positivo, volviendo al final de la lista de imagenes
                    indice = (indice - 1).mod(galeria.size)
                }
            ) {
                Text(
                    text = "Anterior"
                )
            }

            Button(
                onClick = {
                    //Mediante el resto, cuando se llegue a la ultima imagen (indice 4), la operacion devuelve 0
                    //De esta manera se vuelve a la primera imagen de la lista siempre
                    indice = (indice + 1) % galeria.size
                }
            ) {
                Text(
                    text = "Siguiente"
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CarruselImagenesPreview(){
    CarruselImagenes()
}