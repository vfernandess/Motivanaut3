package com.voidx.motivanaut.feature.quote.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.voidx.motivanaut.core.arch.compose.ext.OnEffect
import com.voidx.motivanaut.feature.quote.presentation.QuoteCommand
import com.voidx.motivanaut.feature.quote.presentation.QuoteSideEffect
import com.voidx.motivanaut.feature.quote.presentation.QuoteViewModel
import com.voidx.motivanaut.feature.quote.ui.components.QuoteScreenContent

@Composable
fun QuoteScreen(
    onNavigateToShare: (quoteId: String, imageUrl: String) -> Unit,
    viewModel: QuoteViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.dispatch(QuoteCommand.Load)
    }

    OnEffect(viewModel.sideEffect) { effect ->
        when (effect) {
            is QuoteSideEffect.NavigateToShare -> onNavigateToShare(effect.quoteId, effect.imageUrl)
            is QuoteSideEffect.LaunchShareIntent -> {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "image/*"
                    putExtra(Intent.EXTRA_STREAM, effect.uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                context.startActivity(Intent.createChooser(intent, null))
            }
        }
    }

    QuoteScreenContent(
        state = state,
        onNextQuote = {
            viewModel.dispatch(QuoteCommand.NextQuote)
        },
        onCaptureAndShare = { bitmap ->
            viewModel.dispatch(QuoteCommand.ShareWithCapture(bitmap))
        }
    )
}
