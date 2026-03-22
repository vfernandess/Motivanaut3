package com.voidx.motivanaut.feature.quote.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.voidx.motivanaut.core.designsystem.MotivonautColors
import com.voidx.motivanaut.core.designsystem.MotivonautQuoteTextBrush
import com.voidx.motivanaut.core.designsystem.MotivonautTextStyles
import com.voidx.motivanaut.core.designsystem.Sparkle
import com.voidx.motivanaut.domain.model.Quote

@Composable
fun QuoteCard(quote: Quote, modifier: Modifier = Modifier) {
    val quoteText = remember(quote.text) {
        buildAnnotatedString {
            withStyle(style = SpanStyle(brush = MotivonautQuoteTextBrush)) {
                append("\"${quote.text}\"")
            }
        }
    }

    Column(
        modifier = modifier
            .padding(horizontal = 32.dp)
            .widthIn(max = 300.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Sparkle,
            contentDescription = null,
            tint = MotivonautColors.BrandSparkle,
            modifier = Modifier.size(32.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = quoteText,
            style = MotivonautTextStyles.QuoteDisplay.copy(
                shadow = Shadow(
                    color = Color.Black.copy(alpha = 0.15f),
                    offset = Offset(0f, 4f),
                    blurRadius = 8f
                )
            ),
            textAlign = TextAlign.Center
        )
        if (quote.author.isNotBlank()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = quote.author,
                style = MotivonautTextStyles.QuoteAuthor,
                color = MotivonautColors.BrandCyan,
                textAlign = TextAlign.Center
            )
        }
    }
}
