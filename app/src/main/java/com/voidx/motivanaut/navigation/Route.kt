package com.voidx.motivanaut.navigation

import android.net.Uri

sealed class Route(val route: String) {
    object Share : Route("share/{quoteId}/{imageUrl}") {
        fun createRoute(quoteId: String, imageUrl: String): String =
            "share/$quoteId/${Uri.encode(imageUrl)}"
    }
}
