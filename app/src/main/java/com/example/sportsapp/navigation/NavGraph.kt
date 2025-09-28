package com.example.sportsapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.sportsapp.ui.screens.*

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = BottomNavItem.Home.route) {
        composable(BottomNavItem.Home.route) { HomeScreen() }
        composable(BottomNavItem.Account.route) { AccountScreen() }
        composable(BottomNavItem.Profile.route) { ProfileScreen() }
        composable(BottomNavItem.MySports.route) { MySportsScreen(navController) }


        composable("football") { FootballScreen() }
        composable("basketball") { BasketballScreen() }
    }
}
