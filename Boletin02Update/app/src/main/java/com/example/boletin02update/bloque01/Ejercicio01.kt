package com.example.boletin02update.bloque01

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

var nombre = "Raquel"
var profesion = "Desarrolladora"
var email = "raquel@email.com"
@Composable
fun TarjetaPresentacion(){
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Presentación",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Nombre: $nombre",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Profesión: $profesion",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Email: $email",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TarjetaPresentacionPreview(){
    TarjetaPresentacion()
}