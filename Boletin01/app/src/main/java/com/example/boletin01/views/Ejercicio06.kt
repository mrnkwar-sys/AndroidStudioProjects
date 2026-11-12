package com.example.boletin01.views

import android.widget.RadioButton
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable
fun RoleSelector(selectedOption: String, onOptionSelected: (String) -> Unit){
    val options = listOf<String>(
        "Frontend", "Backend", "Mobile", "Fullstack"
    )

    //selectedOption representa el valor actual y onOptionSelected escribe el nuevo valor seleccionado
    //El valor inicial sera el primer elemento de la lista (no importa mucho porque va a cambiar)
    //val (selectedOption, onOptionSelected) = rememberSaveable() { mutableStateOf(options[0]) }

    Column(
        //Indica que el grupo de elementos es un radioGroup
        modifier = Modifier.selectableGroup()
    ) {
        options.forEach { text ->
            Row(
                modifier = Modifier.fillMaxWidth()
                    .selectable(
                        //Indica si esta opción en la seleccionada actualmente
                        selected = (text == selectedOption),

                        //Al tocar la fila, actualiza el estado con el nuevo valor
                        onClick = {
                            onOptionSelected(text)
                        },
                        role = Role.RadioButton
                    )
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (text == selectedOption),
                    onClick = null
                )
                Text(
                    text = text,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(16.dp))

    }
}