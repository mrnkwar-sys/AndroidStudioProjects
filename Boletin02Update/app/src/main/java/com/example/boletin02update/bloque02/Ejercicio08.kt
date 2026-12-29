package com.example.boletin02update.bloque02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun MenuDesplegable(){
    var expandido by rememberSaveable { mutableStateOf(false) }
    var seleccion by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (seleccion.isBlank()) "No has seleccionado ninguna opción" else "Has seleccionado $seleccion",
            style = MaterialTheme.typography.bodyMedium
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    expandido = !expandido
                }
            ) {
                Text(
                    text = "Mostrar menú"
                )
            }

            DropdownMenu(
                expanded = expandido,
                onDismissRequest = {expandido = false}
            ) {
                DropdownMenuItem(
                    onClick = {
                        seleccion = "Rilakkuma"
                        expandido = false
                    },
                    text = { Text("Rilakkuma") }
                )

                DropdownMenuItem(
                    onClick = {
                        seleccion = "Korilakkuma"
                        expandido = false
                    },
                    text = { Text("Korilakkuma") }
                )

                DropdownMenuItem(
                    onClick = {
                        seleccion = "Kiiroitori"
                        expandido = false
                    },
                    text = { Text("Kiiroitori") }
                )

                DropdownMenuItem(
                    onClick = {
                        seleccion = "Chairoikoguma"
                        expandido = false
                    },
                    text = { Text("Chairoikoguma") }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MenuDesplegablePreview(){
    MenuDesplegable()
}