package com.example.pokedexcompose.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun DetailScreen(
    name: String,
    id: String,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Button(
            onClick = onBack
        ) {
            Text("Volver")
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        AsyncImage(
            model =
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png",

            contentDescription = name,

            modifier = Modifier.size(200.dp)
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(
            text =
                name.replaceFirstChar {
                    it.uppercase()
                },

            style =
                MaterialTheme.typography.headlineMedium
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text =
                "#${id.padStart(3, '0')}"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Text(
            text = "Pokémon de la Pokédex",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}