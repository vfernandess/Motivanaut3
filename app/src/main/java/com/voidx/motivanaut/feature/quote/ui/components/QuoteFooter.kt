package com.voidx.motivanaut.feature.quote.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.voidx.motivanaut.core.designsystem.MotivonautColors
import com.voidx.motivanaut.core.designsystem.MotivonautTextStyles
import com.voidx.motivanaut.feature.quote.presentation.ShareButtonState

@Composable
fun QuoteFooter(
    quoteId: String,
    onShareQuote: (String) -> Unit,
    shareButtonState: ShareButtonState = ShareButtonState.Idle,
    checkmarkScale: Float = 1f,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(start = 28.dp, end = 28.dp, bottom = 22.dp)
    ) {
        TapForNextHint(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 56.dp, bottom = 18.dp)
        )

        QuoteShareButton(
            shareButtonState = shareButtonState,
            checkmarkScale = checkmarkScale,
            onClick = { if (shareButtonState is ShareButtonState.Idle) onShareQuote(quoteId) },
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Composable
private fun TapForNextHint(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = null,
            tint = MotivonautColors.White40,
            modifier = Modifier.size(13.dp)
        )
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = "TAP ANYWHERE",
                color = MotivonautColors.White40,
                style = MotivonautTextStyles.HintLabel
            )
            Text(
                text = "FOR NEXT",
                color = MotivonautColors.White40,
                style = MotivonautTextStyles.HintLabel
            )
        }
    }
}

@Composable
private fun QuoteShareButton(
    shareButtonState: ShareButtonState,
    checkmarkScale: Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .shadow(
                elevation = 24.dp,
                shape = CircleShape,
                ambientColor = MotivonautColors.BrandPink.copy(alpha = 0.72f),
                spotColor = MotivonautColors.BrandPink.copy(alpha = 0.72f)
            )
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        MotivonautColors.BrandPink,
                        MotivonautColors.BrandPurple
                    )
                ),
                shape = CircleShape
            )
            .border(
                width = 1.dp,
                color = MotivonautColors.BrandBorderGlow,
                shape = CircleShape
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(18.dp),
        contentAlignment = Alignment.Center
    ) {
        when (shareButtonState) {
            is ShareButtonState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.size(28.dp),
                    color = MotivonautColors.White,
                    strokeWidth = 2.5.dp
                )
            }
            is ShareButtonState.Ready -> {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Share complete",
                    tint = MotivonautColors.White,
                    modifier = Modifier
                        .size(28.dp)
                        .graphicsLayer {
                            scaleX = checkmarkScale
                            scaleY = checkmarkScale
                        }
                )
            }
            is ShareButtonState.Idle -> {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Share quote",
                    tint = MotivonautColors.White,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Preview
@Composable
private fun QuoteFooterPreview() {
    QuoteFooter(
        quoteId = "1",
        onShareQuote = {},
        shareButtonState = ShareButtonState.Idle,
        checkmarkScale = 1f
    )
}
