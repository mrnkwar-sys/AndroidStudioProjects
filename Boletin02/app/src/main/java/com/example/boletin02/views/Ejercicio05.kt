package com.example.boletin02.views

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.boletin02.R

@Composable
fun TarjetaPerfilInteractiva(){
    var mostrarDescripcion by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        //Aplica una sombra para darle relieve
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.chairoikoguma),
                    contentDescription = "Foto de perfil",
                    //Escala la imagen manteniendo sus proporciones
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                )

                //Separacion horizontal entre la foto y el texto
                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = "Raquel Nkwar",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Desarrolladora Android",
                        style = MaterialTheme.typography.bodyMedium,
                        //onSurfaceVariant se suele usar para elementos secundarios, dando un contraste suave sobre fondos
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            //Separacion vertical tras la cabecera
            Spacer(modifier = Modifier.height(12.dp))

            //Muestra u oculta su contenido con una animacion suave de despliegue/plegado dependiendo del valor de mostrarDescripcion
            AnimatedVisibility(visible = mostrarDescripcion) {
                Column {
                    Text(
                        text = "Apasionada por crear interfaces modernas y fluidas con Jetpack Compose y Kotlin.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    //Separa el texto de la descripcion solo cuando esta es visible
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
            Button(
                //Invierte el valor del booleano cada vez que se pulsa el boton
                onClick = { mostrarDescripcion = !mostrarDescripcion },
                //Alinea el boton a la derecha dentro de Column
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(text = if (mostrarDescripcion) "Ver menos" else "Ver más")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TarjetaPerfilInteractivaPreview() {
    TarjetaPerfilInteractiva()
}