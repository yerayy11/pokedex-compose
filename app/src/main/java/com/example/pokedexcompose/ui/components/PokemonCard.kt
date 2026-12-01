package com.example.pokedexcompose.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pokedexcompose.data.model.Pokemon
import coil.compose.AsyncImage
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme

@Composable
fun PokemonCard(
    pokemon: Pokemon,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),

        onClick = onClick,

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Row(
            modifier = Modifier.padding(16.dp)
        ) {

            AsyncImage(
                model =
                    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${pokemon.id}.png",

                contentDescription =
                    pokemon.name,

                modifier = Modifier.size(80.dp)
            )

            Spacer(
                modifier = Modifier.width(16.dp)
            )

            Column {

                Text(
                    text = pokemon.name.replaceFirstChar {
                        it.uppercase()
                    },

                    style =
                        MaterialTheme.typography.titleMedium
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "#${pokemon.id.padStart(3, '0')}"
                )
            }
        }
    }
}