package com.voidx.motivanaut.feature.quote.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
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
import com.voidx.motivanaut.feature.quote.presentation.ShareButtonState
import com.voidx.motivanaut.feature.quote.ui.components.QuoteScreenContent

@Composable
fun QuoteScreen(
    viewModel: QuoteViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val checkmarkScale by animateFloatAsState(
        targetValue = if (state.shareButtonState is ShareButtonState.Ready) 1f else 0f,
        animationSpec = keyframes {
            durationMillis = 1000
            0f    at 0   using FastOutSlowInEasing
            1.15f at 200
            1f    at 350
            1f    at 950
        },
        finishedListener = { finalValue ->
            if (finalValue == 1f) viewModel.dispatch(QuoteCommand.ShareComplete)
        }
    )

    LaunchedEffect(Unit) {
        viewModel.dispatch(QuoteCommand.Load)
    }

    OnEffect(viewModel.sideEffect) { effect ->
        when (effect) {
            is QuoteSideEffect.LaunchShareIntent -> {
                ShareHelper.launchImageShare(context, effect.uri)
            }
        }
    }

    QuoteScreenContent(
        state = state,
        checkmarkScale = checkmarkScale,
        onNextQuote = {
            viewModel.dispatch(QuoteCommand.NextQuote)
        },
        onCaptureAndShare = { bitmap ->
            viewModel.dispatch(QuoteCommand.ShareWithCapture(bitmap))
        }
    )
}
