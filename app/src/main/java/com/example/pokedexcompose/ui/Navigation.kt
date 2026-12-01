package com.example.pokedexcompose.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.pokedexcompose.ui.screens.DetailScreen
import com.example.pokedexcompose.ui.screens.PokemonScreen

@Composable
fun Navigation() {

    val navController =
        rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "pokemon"
    ) {

        composable("pokemon") {

            PokemonScreen(
                onPokemonClick = { name, id ->

                    navController.navigate(
                        "detail/$name/$id"
                    )
                }
            )
        }

        composable(
            route = "detail/{name}/{id}"
        ) { backStackEntry ->

            val name =
                backStackEntry.arguments
                    ?.getString("name")
                    ?: ""

            val id =
                backStackEntry.arguments
                    ?.getString("id")
                    ?: ""

            DetailScreen(
                name = name,
                id = id,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}