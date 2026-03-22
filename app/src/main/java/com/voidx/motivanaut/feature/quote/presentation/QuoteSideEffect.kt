package com.voidx.motivanaut.feature.quote.presentation

import android.net.Uri

sealed interface QuoteSideEffect {
    data class LaunchShareIntent(val uri: Uri) : QuoteSideEffect
}
