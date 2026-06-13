package com.example.dragonballcharacter.ui.nav

sealed class NavRoutes(val route: String) {
    object CharacterList   : NavRoutes("character_list")
    object CharacterDetail : NavRoutes("character_detail/{characterId}") {
        fun createRoute(id: Int) = "character_detail/$id"
    }
}
