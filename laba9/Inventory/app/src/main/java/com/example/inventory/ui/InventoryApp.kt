package com.example.inventory.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.inventory.ui.home.HomeScreen
import com.example.inventory.ui.item.ItemDetailsScreen
import com.example.inventory.ui.item.ItemEditScreen
import com.example.inventory.ui.item.ItemEntryScreen

@Composable
fun InventoryApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                navigateToItemEntry = { navController.navigate("item_entry") },
                navigateToItemUpdate = { navController.navigate("item_details/$it") }
            )
        }
        composable("item_entry") {
            ItemEntryScreen(navigateBack = { navController.popBackStack() })
        }
        composable(
            route = "item_details/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) {
            ItemDetailsScreen(
                navigateToEditItem = { navController.navigate("item_edit/$it") },
                navigateBack = { navController.navigateUp() }
            )
        }
        composable(
            route = "item_edit/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) {
            ItemEditScreen(navigateBack = { navController.popBackStack() })
        }
    }
}
