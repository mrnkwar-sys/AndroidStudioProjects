package com.example.boletin02update

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.boletin02update.bloque01.Estilos
import com.example.boletin02update.bloque01.FichaPerfil
import com.example.boletin02update.bloque01.LayoutFlexible
import com.example.boletin02update.bloque01.PanelSecciones
import com.example.boletin02update.bloque01.TarjetaPresentacion
import com.example.boletin02update.bloque01.TarjetaProducto
import com.example.boletin02update.bloque02.CambiadorColor
import com.example.boletin02update.bloque02.CampoTextoVivo
import com.example.boletin02update.bloque02.CitasAleatorias
import com.example.boletin02update.bloque02.Contador
import com.example.boletin02update.bloque02.MenuDesplegable
import com.example.boletin02update.bloque02.MenuDesplegableExposed
import com.example.boletin02update.bloque02.MostrarOcultarAnimacion
import com.example.boletin02update.bloque02.PrimeraInteraccion
import com.example.boletin02update.bloque02.TextoAjustable
import com.example.boletin02update.ui.theme.Boletin02UpdateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Boletin02UpdateTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(innerPadding)
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    paddingValues: PaddingValues = PaddingValues(0.dp)
){
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PrimeraInteraccion()
        Contador()
        CitasAleatorias()
        CambiadorColor()
        CampoTextoVivo()
        TextoAjustable()
        MostrarOcultarAnimacion()
        MenuDesplegable()
        MenuDesplegableExposed()
    }
}