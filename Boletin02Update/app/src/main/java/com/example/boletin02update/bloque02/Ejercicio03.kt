package com.example.boletin02update.bloque02

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun CitasAleatorias(){
    data class Cita (
        val texto: String,
        val autor: String,
        val color: Color
    )

    val listaCitas = listOf(
        Cita("Vivir es descender a lo largo de los días por una sima de relámpagos y recuerdos", "Manuel Álvarez Ortega", Color.GRAY)
    )
}