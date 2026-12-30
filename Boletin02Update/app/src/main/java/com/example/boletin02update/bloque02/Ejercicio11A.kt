package com.example.boletin02update.bloque02

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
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
fun ContadorAnimadoA(){
    var contador by rememberSaveable { mutableIntStateOf(0) }
    //Intercala valores intermedios entre el origen y el destino
    val animado by animateIntAsState(
        targetValue = contador,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "$animado",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            //Para que se vea la animacion (el recorrido desde el numero origen al numero destino) es necesario decrementar/incrementar en grandes saltos
            //Si se sumara/restara de 1 en 1, no habria numeros intermedios que mostrar
            Button(
                onClick = {
                    contador += 100
                }
            ) {
                Text("+100")
            }

            Button(
                onClick = {
                    contador -= 100
                }
            ) {
                Text("-100")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorAnimadoAPreview(){
    ContadorAnimadoA()
}