package com.example.listacontactosjpc.views

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.listacontactosjpc.data.ContactoRepository

@Composable
fun ContactsScreen(modifier: Modifier = Modifier) {
    val lista = ContactoRepository.getAll()
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding)
        ) {	// Scroll vertical,
            items(lista) { itemContacto ->
                ContactRow(contacto = itemContacto)
            }
        }
    }
}
