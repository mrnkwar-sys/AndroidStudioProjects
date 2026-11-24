package com.example.boletin02update.bloque01

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.boletin02update.R

@Composable
fun FichaPerfil(){
    var nombre = "Raquel"
    var profesion = "Desarrolladora"
    var edad = 19

    Box(
        modifier = Modifier
            .fillMaxHeight()
            .padding(16.dp)
    ){
        Image(
            painter = painterResource(R.drawable.rilakkuma_bag),
            contentDescription = "Bolso de Rilakkuma",
            contentScale = ContentScale.Crop
        )
        Card(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(y = 40.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            elevation = CardDefaults.cardElevation(8.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Nombre: $nombre"
                )
                Text(
                    text = "Profesión: $profesion"
                )
                Text(
                    text = "Nombre: $edad"
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {

                },
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = "Llamar"
                )
            }
            Button(
                onClick = {

                },
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = "Mensaje"
                )
            }
            Button(
                onClick = {

                },
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = "Seguir"
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FichaPerfilPreview(){
    FichaPerfil()
}