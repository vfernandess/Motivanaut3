package com.voidx.motivanaut.feature.quote.ui.components

import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.unit.dp
import com.voidx.motivanaut.core.designsystem.MotivonautColors
import com.voidx.motivanaut.feature.quote.presentation.QuoteContentPhase
import com.voidx.motivanaut.feature.quote.presentation.QuoteError
import com.voidx.motivanaut.feature.quote.presentation.QuoteState
import kotlinx.coroutines.launch

@Composable
fun QuoteScreenContent(
    state: QuoteState,
    onNextQuote: () -> Unit,
    onCaptureAndShare: (Bitmap) -> Unit,
    checkmarkScale: Float = 1f,
    modifier: Modifier = Modifier
) {
    val contentPhase = state.contentPhase
    val nextQuoteInteraction = remember { MutableInteractionSource() }
    val graphicsLayer = rememberGraphicsLayer()
    val scope = rememberCoroutineScope()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MotivonautColors.Background)
            .clickable(
                interactionSource = nextQuoteInteraction,
                indication = null,
                onClick = {
                    if (contentPhase == QuoteContentPhase.Loaded) {
                        onNextQuote()
                    }
                }
            )
    ) {
        // Capturable layer: background + quote body only (footer and progress are excluded)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawWithContent {
                    graphicsLayer.record { this@drawWithContent.drawContent() }
                    drawLayer(graphicsLayer)
                }
        ) {
            QuoteBackground(
                currentIndex = state.currentIndex,
                imageUrl = state.currentImage?.url,
                modifier = Modifier.fillMaxSize()
            )

            when (contentPhase) {
                QuoteContentPhase.Loading ->
                    QuoteContentLoading(
                        modifier = Modifier.align(Alignment.Center)
                    )

                QuoteContentPhase.Empty ->
                    QuoteContentMessage(
                        message = "No quotes available yet.",
                        modifier = Modifier.align(Alignment.Center)
                    )

                is QuoteContentPhase.Error ->
                    QuoteContentMessage(
                        message = contentPhase.error.asMessage(),
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(horizontal = 32.dp)
                    )

                QuoteContentPhase.Loaded ->
                    QuoteBodyContent(state = state)
            }
        }

        // Non-capturable overlays: always visible, never included in the shared bitmap
        if (contentPhase == QuoteContentPhase.Loaded) {
            QuoteProgressIndicator(
                current = state.currentIndex + 1,
                total = state.deckSize,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(top = 18.dp, end = 20.dp)
            )

            state.currentQuote?.let { quote ->
                QuoteFooter(
                    quoteId = quote.id,
                    shareButtonState = state.shareButtonState,
                    checkmarkScale = checkmarkScale,
                    onShareQuote = { _ ->
                        scope.launch {
                            withFrameNanos { }
                            val bitmap = graphicsLayer.toImageBitmap().asAndroidBitmap()
                            onCaptureAndShare(bitmap)
                        }
                    },
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }
        }
    }
}

private fun QuoteError.asMessage(): String = when (this) {
    QuoteError.Generic -> "Unable to load quotes right now."
    is QuoteError.Message -> value
}
