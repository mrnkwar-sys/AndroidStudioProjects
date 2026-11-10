package com.example.boletin01.views

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.boletin01.R
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun ProfileHeader(){
    val modifier: Modifier = Modifier
    Row(
        Modifier.fillMaxWidth().
        border(
            width = 2.dp,
            color = Color.Black,
            shape = RoundedCornerShape(16.dp)
        ).
        padding(20.dp)
    ) {
        UserAvatar(R.drawable.chairoikoguma)
        Column() {
            HeaderBanner("Raquel")
            Text("Desarrolladora de aplicaciones multiplataforma")
        }
    }
}