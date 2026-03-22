package com.voidx.motivanaut.feature.quote.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import com.voidx.motivanaut.core.designsystem.MotivonautColors

@Composable
fun QuoteBackground(
    currentIndex: Int,
    imageUrl: String?,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MotivonautColors.Background)
    ) {
        AnimatedContent(
            targetState = currentIndex to imageUrl,
            transitionSpec = {
                fadeIn(animationSpec = tween(durationMillis = 800)) togetherWith
                    fadeOut(animationSpec = tween(durationMillis = 450))
            },
            label = "background"
        ) { (_, currentImageUrl) ->
            if (currentImageUrl != null) {
                AsyncImage(
                    model = currentImageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .drawWithCache {
                            onDrawWithContent {
                                drawContent()
                                drawRect(MotivonautColors.BackgroundScrim)
                            }
                        },
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    MotivonautColors.QuoteGradientTop,
                                    MotivonautColors.QuoteGradientMiddle,
                                    MotivonautColors.QuoteGradientBottom,
                                    MotivonautColors.QuoteGradientFade
                                )
                            )
                        )
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Transparent,
                            MotivonautColors.QuoteGradientFade.copy(alpha = 0.74f)
                        )
                    )
                )
        )
    }
}
