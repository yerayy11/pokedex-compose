package com.example.pokedexcompose.ui.screens

import com.example.pokedexcompose.data.model.Pokemon

sealed class UiState {

    object Loading : UiState()

    data class Success(
        val pokemonList: List<Pokemon>
    ) : UiState()

    data class Error(
        val message: String
    ) : UiState()

    object Empty : UiState()
}