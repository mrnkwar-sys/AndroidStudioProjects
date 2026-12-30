package com.example.boletin02update.bloque02

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

enum class Vista { PERFIL, CONFIGURACION }

@Composable
fun PerfilScreen(irAConfiguracion: () -> Unit){
    Column (
        modifier = Modifier
            .size(200.dp)
            .background(Color(0xffffdb00))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = "Estás en Perfil",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = irAConfiguracion
        ) {
            Text("Ir a Configuración")
        }
    }
}

@Composable
fun ConfiguracionScreen(irAPerfil: () -> Unit){
    Column (
        modifier = Modifier
            .size(200.dp)
            .background(Color(0xffff8100))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = "Estás en Configuración",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = irAPerfil
        ) {
            Text("Ir a Perfil")
        }
    }
}

@Composable
fun AlternadorVistas(){
    var vista by rememberSaveable { mutableStateOf(Vista.PERFIL) }

    AnimatedContent(
        modifier = Modifier
            .fillMaxWidth(),
        targetState = vista
    ) { targetVista ->
        when (targetVista) {
            Vista.PERFIL -> PerfilScreen(
                irAConfiguracion = { vista = Vista.CONFIGURACION}
            )
            Vista.CONFIGURACION -> ConfiguracionScreen(
                irAPerfil = { vista = Vista.PERFIL}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AlternadorVistasPreview(){
    AlternadorVistas()
}