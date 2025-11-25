package com.defey.myappstest

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.defey.myappstest.screens.DetailAppScreen
import com.defey.myappstest.screens.ListAppsScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.AppList.route) {
        composable(Screen.AppList.route) {
            ListAppsScreen(navController)
        }
        composable(
            Screen.AppDetails.route,
            arguments = listOf(navArgument("packageName") { type = NavType.StringType })
        ) { backStackEntry ->
            val packageName = backStackEntry.arguments?.getString("packageName")
            DetailAppScreen(packageName, navController)
        }
    }
}
