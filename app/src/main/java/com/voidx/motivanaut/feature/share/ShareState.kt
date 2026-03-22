package com.voidx.motivanaut.feature.share

import android.net.Uri
import com.voidx.motivanaut.domain.model.Quote

data class ShareState(
    val quote: Quote? = null,
    val imageUrl: String = "",
    val capturedImageUri: Uri? = null,
    val isLoading: Boolean = true
)
