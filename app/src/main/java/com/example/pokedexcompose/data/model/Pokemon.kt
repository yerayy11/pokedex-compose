package com.example.pokedexcompose.data.model

data class Pokemon(
    val name: String,
    val url: String
) {

    val id: String
        get() =
            url.trimEnd('/')
                .split("/")
                .last()
}