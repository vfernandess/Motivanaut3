package com.voidx.motivanaut.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.voidx.motivanaut.feature.quote.QUOTE_ROUTE
import com.voidx.motivanaut.feature.quote.quoteScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = QUOTE_ROUTE) {
        quoteScreen()
    }
}
