package com.example.sportsapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem("home", "Home", Icons.Filled.Home)
    object Account : BottomNavItem("account", "Account", Icons.Filled.AccountCircle)
    object Profile : BottomNavItem("profile", "Profile", Icons.Filled.Person)
    object MySports : BottomNavItem("mysports", "My Sports", Icons.Filled.SportsSoccer)
}
