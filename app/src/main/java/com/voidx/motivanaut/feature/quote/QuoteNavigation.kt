package com.voidx.motivanaut.feature.quote

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.voidx.motivanaut.feature.quote.ui.QuoteScreen

const val QUOTE_ROUTE = "quote"

fun NavController.navigateToQuote() {
    navigate(QUOTE_ROUTE)
}

fun NavGraphBuilder.quoteScreen(
    onNavigateToShare: (quoteId: String, imageUrl: String) -> Unit
) {
    composable(route = QUOTE_ROUTE) {
        QuoteScreen(onNavigateToShare = onNavigateToShare)
    }
}
