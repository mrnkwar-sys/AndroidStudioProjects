package com.example.boletin02update.bloque02

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ContadorAnimadoB(){
    var contador by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedContent(
            targetState = contador,
            transitionSpec = {
                //Tanto en slideInVertically como en slideOutVertically, it representa la altura del elemento a animar
                //0 es la posicion normal del texto en pantalla, los valores positivos (+it) estan debajo de la posicion normal y los negativos (-it), encima
                //initialState es el numero que estaba antes en la pantalla
                if (targetState > initialState) {
                    //slideInVertically { desplazamientoInicial } le dice desde dónde viene el número nuevo para llegar a 0
                    //slideOutVertically { desplazamientoFinal } le dice hacia dónde se va el número antiguo partiendo de 0
                    //(it) empieza abajo y sube hasta su sitio (0)
                    slideInVertically { it } + fadeIn() togetherWith
                            //(-it) sale hacia arriba
                            slideOutVertically { -it } + fadeOut()
                } else {
                    //(-it) empieza arriba y baja hasta su sitio (0)
                    slideInVertically { -it } + fadeIn() togetherWith
                            //(it) sale hacia abajo
                    slideOutVertically { it } + fadeOut()
                }
            }
        ) {
            value ->
            Text(
                text = "$value",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    ++contador
                }
            ) {
                Text("+")
            }

            Button(
                onClick = {
                    --contador
                }
            ) {
                Text("-")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorAnimadoBPreview(){
    ContadorAnimadoB()
}