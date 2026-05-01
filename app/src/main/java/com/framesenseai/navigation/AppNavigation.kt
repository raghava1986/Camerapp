package com.framesenseai.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.framesenseai.model.CoachMode
import com.framesenseai.ui.screens.CameraCoachScreen
import com.framesenseai.ui.screens.HomeScreen
import com.framesenseai.ui.screens.ReviewScreen
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(onStart = { mode -> navController.navigate("camera/${mode.name}") })
        }
        composable("camera/{mode}", arguments = listOf(navArgument("mode") { type = NavType.StringType })) { backStack ->
            val mode = CoachMode.valueOf(backStack.arguments?.getString("mode") ?: CoachMode.NORMAL.name)
            CameraCoachScreen(
                mode = mode,
                onBack = { navController.popBackStack() },
                onCaptured = { uri ->
                    val encoded = URLEncoder.encode(uri, StandardCharsets.UTF_8.toString())
                    navController.navigate("review/$encoded")
                }
            )
        }
        composable("review/{imageUri}", arguments = listOf(navArgument("imageUri") { type = NavType.StringType })) { backStack ->
            val uri = android.net.Uri.decode(backStack.arguments?.getString("imageUri").orEmpty())
            ReviewScreen(
                imageUri = uri,
                onRetake = { navController.popBackStack("home", false) },
                onSave = { navController.popBackStack("home", false) }
            )
        }
    }
}
