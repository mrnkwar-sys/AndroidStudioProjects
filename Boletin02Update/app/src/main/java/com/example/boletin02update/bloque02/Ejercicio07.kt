package com.example.boletin02update.bloque02

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun MostrarOcultarAnimacion(){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        var expandido by remember { mutableStateOf(false) }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                //Suaviza el cambio de altura de la tarjeta cuando se muestra/oculta el texto
                .animateContentSize()
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        modifier = Modifier.size(48.dp),
                        imageVector = Icons.Default.Person,
                        contentDescription = "Avatar de perfil"
                    )
                    Column {
                        Text(
                            text = "Raquel Nkwar",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Desarrolladora Android",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                AnimatedVisibility(
                    visible = expandido,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Text(
                        modifier = Modifier.padding(12.dp),
                        text = "Apasionada por JetPack Compose y la arquitectura limpia",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
                        expandido = !expandido
                    }
                ) {
                    Text(
                        text = if (expandido) "Ver menos" else "Ver más"
                    )
                }
            }
        }

        //Opciones avanzadas con Sliders
        var mostrarOpciones by remember { mutableStateOf(false) }
        var brillo by remember { mutableFloatStateOf(50f) }
        var volumen by remember { mutableFloatStateOf(70f) }
        var contraste by remember { mutableFloatStateOf(30f) }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize()
        ) {
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    mostrarOpciones = !mostrarOpciones
                }
            ) {
                Text(
                    text = if (mostrarOpciones) {
                        "Ocultar opciones avanzadas"
                    } else {
                        "Mostrar opciones avanzadas"
                    }
                )
            }

            AnimatedVisibility(
                visible = mostrarOpciones,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Brillo: ${brillo.toInt()}%"
                    )
                    Slider(
                        value = brillo,
                        onValueChange = { brillo = it },
                        valueRange = 0f..100f
                    )

                    Text(
                        text = "Volumen: ${volumen.toInt()}%"
                    )
                    Slider(
                        value = volumen,
                        onValueChange = { volumen = it },
                        valueRange = 0f..100f
                    )

                    Text(
                        text = "Contraste: ${contraste.toInt()}%"
                    )
                    Slider(
                        value = contraste,
                        onValueChange = { contraste = it },
                        valueRange = 0f..100f
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MostrarOcultarAnimacionPreview(){
    MostrarOcultarAnimacion()
}