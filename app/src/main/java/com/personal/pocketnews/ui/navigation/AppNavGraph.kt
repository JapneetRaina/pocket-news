// File: ui/navigation/NavGraph.kt
package com.personal.pocketnews.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.personal.pocketnews.ui.main.MainScreen
import com.personal.pocketnews.ui.splash.BubbleSplashScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            BubbleSplashScreen(onFinished = {
                navController.navigate("main") {
                    popUpTo("splash") { inclusive = true }
                }
            })
        }

        composable("main") {
            MainScreen()
        }
    }
}
