package com.example.organizadordiario.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.organizadordiario.MainScreen
import com.example.organizadordiario.repo.Repository
import com.example.organizadordiario.ui.CalendarScreen
import com.example.organizadordiario.ui.ReminderCreateScreen
import com.example.organizadordiario.ui.SettingsScreen
import androidx.compose.ui.platform.LocalContext

@Composable
fun NavGraph(navController: NavHostController, repo: Repository) {
    NavHost(navController, startDestination = "main") {
        composable("main") { MainScreen(repo, navController) }
        composable("calendar") { CalendarScreen(repo) }
        composable("new_reminder") { ReminderCreateScreen(repo) { navController.popBackStack() } }
        composable("settings") { SettingsScreen() }
    }
}
