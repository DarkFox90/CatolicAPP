package com.carlos.divinekey.navigation

import kotlinx.serialization.Serializable

// Cada pantalla es un tipo serializable: el compilador valida la navegación
@Serializable
sealed interface Destination {
    @Serializable data object Home : Destination
    @Serializable data object Personajes : Destination
    @Serializable data object Sacramentos : Destination
    @Serializable data object Historias : Destination
}