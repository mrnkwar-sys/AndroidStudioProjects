package com.example.boletin01.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Locale
import kotlin.math.roundToLong

@Composable
fun ExperienceSlider(sliderValue: Float, onExperienceChange: (Float) -> Unit){
    //Lo situamos inicialmente a la mitad del valor total que puede alcanzar
    //var sliderValue by rememberSaveable { mutableStateOf(50f) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        //Formatea el valor para poder mostrar un decimal
        val formattedValue = String.format(Locale.US, "%.1f", sliderValue)

        Text(
            text = "Experiencia: $formattedValue años",
            style = MaterialTheme.typography.bodyLarge
        )

        Slider(
            value = sliderValue,
            onValueChange = onExperienceChange,
            valueRange = 0f..100f, //Rango de valores (mínimo y máximo)
        )
    }
}