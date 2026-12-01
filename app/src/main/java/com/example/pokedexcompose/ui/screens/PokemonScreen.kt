package com.example.pokedexcompose.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.pokedexcompose.data.network.RetrofitInstance
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.example.pokedexcompose.ui.components.PokemonCard
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Scaffold
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonScreen(
    onPokemonClick: (String, String) -> Unit
) {

    var uiState by remember {
        mutableStateOf<UiState>(UiState.Loading)
    }

    var searchText by remember {
        mutableStateOf("")
    }


    suspend fun loadPokemon() {

        try {

            val response =
                RetrofitInstance.api.getPokemonList()

            uiState =
                if (response.results.isEmpty()) {
                    UiState.Empty
                } else {
                    UiState.Success(response.results)
                }

        } catch (e: Exception) {

            uiState =
                UiState.Error(
                    e.message ?: "Error desconocido"
                )
        }
    }

    LaunchedEffect(Unit) {

        loadPokemon()
    }

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(
                title = {
                    Text("Pokédex Compose")
                }
            )
        }

    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {


    when (val state = uiState) {

            UiState.Loading ->
                CircularProgressIndicator()

            UiState.Empty ->
                Text("No hay Pokémon")

            is UiState.Error ->
                Text(state.message)

            is UiState.Success -> {

                val filteredList =
                    state.pokemonList
                        .filter {
                            it.name.contains(
                                searchText,
                                ignoreCase = true
                            )
                        }


                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                ) {

                    Text(
                        text =
                            "Pokémon encontrados: ${filteredList.size}"
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    OutlinedTextField(
                        value = searchText,
                        onValueChange = {
                            searchText = it
                        },
                        label = {
                            Text("Buscar Pokémon")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    LazyColumn {

                        items(filteredList) { pokemon ->

                            PokemonCard(
                                pokemon = pokemon,

                                onClick = {

                                    onPokemonClick(
                                        pokemon.name,
                                        pokemon.id
                                    )
                                }
                            )
                        }
                    }
                }
            }
            }
        }
    }
}