package com.voidx.motivanaut.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.voidx.motivanaut.feature.quote.QUOTE_ROUTE
import com.voidx.motivanaut.feature.quote.quoteScreen
import com.voidx.motivanaut.feature.share.ShareScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = QUOTE_ROUTE) {
        quoteScreen(
            onNavigateToShare = { quoteId, imageUrl ->
                navController.navigate(Route.Share.createRoute(quoteId, imageUrl))
            }
        )
        composable(
            route = Route.Share.route,
            arguments = listOf(
                navArgument("quoteId") { type = NavType.StringType },
                navArgument("imageUrl") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val quoteId = backStackEntry.arguments?.getString("quoteId") ?: ""
            val imageUrl = backStackEntry.arguments?.getString("imageUrl")?.let { Uri.decode(it) } ?: ""
            ShareScreen(
                quoteId = quoteId,
                imageUrl = imageUrl,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
