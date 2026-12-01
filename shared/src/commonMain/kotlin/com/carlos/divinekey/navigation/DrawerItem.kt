package com.carlos.divinekey.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

data class DrawerItem(
    val label: String,
    val icon: ImageVector,
    val destination: Destination
)

// Opciones del menú lateral; se agregan más en etapas futuras
val drawerItems = listOf(
    DrawerItem("Inicio", Icons.Filled.Home, Destination.Home),
    DrawerItem("Personajes", Icons.Filled.Person, Destination.Personajes),
    DrawerItem("Sacramentos", Icons.Filled.Favorite, Destination.Sacramentos),
    DrawerItem("Historias", Icons.AutoMirrored.Filled.List, Destination.Historias),
)