package com.example.boletin01.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

//Clase sencilla que representa cada opción
data class Option(
    val id: Int,
    val text: String,
    val isChecked: Boolean = false
)

@Composable
fun TechInterests(){
    val options = rememberSaveable {
        //Lista observable; al añadir, eliminar o reemplazar un elemento, Compose redibuja la pantalla automáticamente
        mutableStateListOf(
            Option(1, "Kotlin"),
            Option(2, "Jetpack Compose"),
            Option(3, "Corrutinas")
        )
    }

    //Guarda solo las opciones marcadas
    val selectedOptions = options.filter { it.isChecked }

    Column {
        //Recorremos la lista de opciones
        //index da la posición en la lista y option el objeto de esa posición
        options.forEachIndexed { index, option ->
            //Alinea la el checkbox con el texto que lo identifica
            Row (
               modifier = Modifier
                   //La fila ocupa todo el ancho disponible de la pantalla
                   .fillMaxWidth()
                   //toggleable hace que cualquier elemento sea interactuable para cambiar de estado ON/OFF (true/false)
                   .toggleable(
                       //Guarda el estado actual de la opcion
                       value = option.isChecked,

                       //Cuando el usuario toca la opcion, el valor opuesto al actual se guarda en newValue
                       onValueChange = { newValue ->
                           //Reemplaza el objeto antiguo por una copia exacta con la propiedad isChecked modificada
                           options[index] = option.copy(isChecked = newValue)
                       },
                       //Servicio de accesibilidad que informa de que la fila es un checkbox
                       role = Role.Checkbox
                   )
                   .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    //Dibuja la opción en la pantalla marcada o no dependiendo del valor isChecked
                    checked = option.isChecked,

                    //Como el control lo lleva toggleable, marcamos esto a null
                    onCheckedChange = null
                )
                Text(
                    text = option.text,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Text(
            text = "Seleccionadas: ${selectedOptions.size} de ${options.size}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(16.dp))
    }
}