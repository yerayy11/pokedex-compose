package com.example.pokedexcompose.data.network

import com.example.pokedexcompose.data.model.PokemonResponse
import retrofit2.http.GET

interface ApiService {

    @GET("pokemon?limit=151")
    suspend fun getPokemonList(): PokemonResponse

}