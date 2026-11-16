package com.example.boletin01.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.boletin01.R

data class DevProfile(
    val id: Int,
    val name: String,
    val role: String,
    val avatarUrl: String
)

//Lista simulada de desarrolladores
val sampleDevProfiles = listOf(
    DevProfile(1, "Ana García", "Android Developer", "https://avatars.githubusercontent.com/u/1?v=4"),
    DevProfile(2, "Carlos Mendoza", "Backend Engineer", "https://i.pravatar.cc/150?img=2"),
    DevProfile(3, "Lucía Fernández", "Frontend Developer", "https://i.pravatar.cc/150?img=3"),
    DevProfile(4, "Javier Ruiz", "Fullstack Developer", "https://i.pravatar.cc/150?img=4"),
    DevProfile(5, "Elena Torres", "Mobile Architect", "https://i.pravatar.cc/150?img=5"),
    DevProfile(6, "Miguel Ángel Soto", "DevOps Engineer", "https://i.pravatar.cc/150?img=6"),
    DevProfile(7, "Sofía Navarro", "UI/UX Designer", "https://i.pravatar.cc/150?img=7"),
    DevProfile(8, "David Morales", "iOS Developer", "https://i.pravatar.cc/150?img=8"),
    DevProfile(9, "Paula Jiménez", "Data Engineer", "https://i.pravatar.cc/150?img=9"),
    DevProfile(10, "Alejandro Castro", "QA Automation", "https://avatars.githubusercontent.com/u/2?v=4")
)

@Composable
fun DevDirectoryScreen(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues = PaddingValues(0.dp)
){
    //Almacena el texto de busqueda introducido por el usuario
    var searchQuery by remember { mutableStateOf("") }

    //Lista filtrada por nombre o rol ignorando las mayusculas/minusculas
    var filteredProfiles = remember (searchQuery){
        if (searchQuery.isBlank()){
            sampleDevProfiles
        } else {
            sampleDevProfiles.filter { profile ->
                profile.name.contains(searchQuery, ignoreCase = true) ||
                        profile.role.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(paddingValues)
    ) {
        //Barra de busqueda
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = { Text("Buscar por nombre o rol...")},
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar"
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()){
                    IconButton(onClick = { searchQuery = ""}) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Limpiar búsqueda"
                        )
                    }
                }
            },
            singleLine = true
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = filteredProfiles,
                key = { dev -> dev.id }
            ){ developer ->
                DevProfileCard(developer = developer)
            }
        }
    }
}

@Composable
fun DevProfileCard(developer: DevProfile){
    var isLiked by rememberSaveable { mutableStateOf(false) }

    //Numero inicial simulado
    var likesCount by rememberSaveable { mutableIntStateOf(developer.id * 7) }
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AsyncImage(
                model = developer.avatarUrl,
                contentDescription = "Avatar de ${developer.name}",
                placeholder = painterResource(id = R.drawable.slimeicon),
                error = painterResource(R.drawable.slimeicon),
                onError = { state ->
                    android.util.Log.e("COIL_ERROR", "Fallo al cargar ${developer.avatarUrl}", state.result.throwable)
                },
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
            )

            //Modifier.weight(1f) hace que el texto ocupe el espacio central y empuje el corazon a la derecha
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = developer.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = developer.role,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ){
                //Invierte el valor de isLikes y suma o resta 1 al contador de Likes
                IconButton(
                    onClick = {
                        isLiked = !isLiked
                        if (isLiked) {
                            likesCount++
                        } else {
                            likesCount--
                        }
                    }
                ) {
                    //El corazon se colorea de rojo si esta marcado, o deja el borde gris si no
                    Icon(
                        imageVector = if (isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = if (isLiked) "Quitar Me Gusta" else "Dar Me Gusta",
                        tint = if (isLiked) Color.Red else Color.Gray
                    )
                }

                Text(
                    text = likesCount.toString(),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}