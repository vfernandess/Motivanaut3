package com.voidx.motivanaut.feature.quote.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.voidx.motivanaut.core.designsystem.MotivonautColors
import com.voidx.motivanaut.core.designsystem.MotivonautTypography
import com.voidx.motivanaut.domain.model.Quote
import com.voidx.motivanaut.feature.quote.presentation.QuoteState

@Composable
fun QuoteContentLoading(modifier: Modifier = Modifier) {
    CircularProgressIndicator(
        modifier = modifier,
        color = MotivonautColors.BrandCyan,
        trackColor = MotivonautColors.White20.copy(alpha = 0.54f)
    )
}

@Composable
fun QuoteContentMessage(
    message: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(
                color = MotivonautColors.FeedbackBackground,
                shape = RoundedCornerShape(20.dp)
            )
            .border(
                width = 1.dp,
                color = MotivonautColors.White20,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(horizontal = 20.dp, vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            color = MotivonautColors.White,
            textAlign = TextAlign.Center,
            style = MotivonautTypography.bodyLarge
        )
    }
}

@Composable
fun BoxScope.QuoteBodyContent(
    state: QuoteState,
) {
    QuoteBody(
        currentIndex = state.currentIndex,
        currentQuote = state.currentQuote,
        modifier = Modifier.fillMaxSize()
    )
}

@Composable
private fun QuoteBody(
    currentIndex: Int,
    currentQuote: Quote?,
    modifier: Modifier = Modifier
) {
    AnimatedContent(
        targetState = currentIndex to currentQuote,
        transitionSpec = {
            fadeIn(animationSpec = tween(durationMillis = 650)) togetherWith
                    fadeOut(animationSpec = tween(durationMillis = 320))
        },
        label = "quote",
        modifier = modifier
    ) { (_, quote) ->
        quote?.let {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                QuoteCard(quote = it)
            }
        }
    }
}
