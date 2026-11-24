package com.example.boletin02update.bloque01

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun PanelSecciones(){
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.Cyan)
        ) {
            Text(
                text = "Título",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "Subtítulo",
                style = MaterialTheme.typography.titleMedium
            )
        }
        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod " +
                        "tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, " +
                        "quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. " +
                        "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat " +
                        "nulla pariatur Sed ut perspiciatis unde omnis iste natus error sit voluptatem " +
                        "accusantium doloremque laudantium, totam rem aperiam, eaque ipsa quae ab " +
                        "illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo. " +
                        "Nemo enim ipsam voluptatem quia voluptas sit aspernatur aut odit aut fugit, " +
                        "sed quia consequuntur magni dolores eos qui ratione voluptatem sequi nesciunt." +
                        " Neque porro quisquam est, qui dolorem ipsum quia dolor sit amet, consectetur, " +
                        "adipisci velit, sed quia non numquam eius modi tempora incidunt ut labore et " +
                        "dolore magnam aliquam quaerat voluptatem. Ut enim ad minima veniam, quis nostrum " +
                        "exercitationem ullam corporis suscipit laboriosam, nisi ut aliquid ex ea " +
                        "commodi consequatur? Quis autem vel eum iure reprehenderit qui in ea voluptate " +
                        "velit esse quam nihil molestiae consequatur, vel illum qui dolorem eum fugiat " +
                        "quo voluptas nulla pariatur?",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "At vero eos et accusamus et iusto odio dignissimos ducimus qui blanditiis " +
                        "praesentium voluptatum deleniti atque corrupti quos dolores et quas " +
                        "molestias excepturi sint occaecati cupiditate non provident, similique sunt" +
                        " in culpa qui officia deserunt mollitia animi, id est laborum et dolorum " +
                        "fuga. Et harum quidem rerum facilis est et expedita distinctio. Nam libero " +
                        "tempore, cum soluta nobis est eligendi optio cumque nihil impedit quo minus" +
                        " id quod maxime placeat facere possimus, omnis voluptas assumenda est, " +
                        "omnis dolor repellendus. Temporibus autem quibusdam et aut officiis debitis" +
                        " aut rerum necessitatibus saepe eveniet ut et voluptates repudiandae sint " +
                        "et molestiae non recusandae. Itaque earum rerum hic tenetur a sapiente " +
                        "delectus, ut aut reiciendis voluptatibus maiores alias consequatur aut " +
                        "perferendis doloribus asperiores repellat.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {

                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Aceptar")
            }
            Button(
                onClick = {

                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Cancelar")
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PanelSeccionesPreview(){
    PanelSecciones()
}