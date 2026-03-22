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
import androidx.compose.ui.unit.dp
import com.voidx.motivanaut.core.designsystem.MotivonautColors
import com.voidx.motivanaut.core.designsystem.MotivonautTextStyles

@Composable
fun QuoteFooter(
    quoteId: String,
    onShareQuote: (String) -> Unit,
    isSharing: Boolean = false,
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
            isSharing = isSharing,
            onClick = { if (!isSharing) onShareQuote(quoteId) },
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
    isSharing: Boolean,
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
        if (isSharing) {
            CircularProgressIndicator(
                modifier = Modifier.size(28.dp),
                color = MotivonautColors.White,
                strokeWidth = 2.5.dp
            )
        } else {
            Icon(
                imageVector = Icons.Default.Share,
                contentDescription = "Share quote",
                tint = MotivonautColors.White,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}
