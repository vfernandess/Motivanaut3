package com.voidx.motivanaut.feature.share

import android.net.Uri

sealed class ShareSideEffect {
    data class LaunchShareIntent(val platform: SharePlatform, val imageUri: Uri) : ShareSideEffect()
}
