package com.voidx.motivanaut.core.designsystem

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object MotivonautColors {
    val Background = Color(0xFF02000A)
    val BackgroundScrim = Color(0x59000000)

    val White = Color(0xFFFFFFFF)
    val White80 = Color(0xCCFFFFFF)
    val White40 = Color(0x66FFFFFF)
    val White20 = Color(0x33FFFFFF)
    val White15 = Color(0x26FFFFFF)
    val White10 = Color(0x1AFFFFFF)

    val BrandCyan = Color(0xFF53EAFD)
    val BrandPink = Color(0xFFC800DE)
    val BrandPurple = Color(0xFF4F39F6)
    val BrandMagenta = Color(0x80E12AFB)
    val BrandSparkle = Color(0xFFE66BFF)
    val BrandBorderGlow = Color(0x4DED6AFF)

    val QuoteGradientTop = Color(0xFF1E1A4D)
    val QuoteGradientMiddle = Color(0xE60A0514)
    val QuoteGradientBottom = Color(0xFF160015)
    val QuoteGradientFade = Color(0xFF010006)

    val QuoteTextGradientStart = Color(0xFFFFFFFF)
    val QuoteTextGradientMiddle = Color(0xFFF5FBFF)
    val QuoteTextGradientEnd = Color(0xFFA2F4FD)

    val FeedbackBackground = Color(0x24FFFFFF)
}

val MotivonautQuoteTextBrush = Brush.linearGradient(
    colors = listOf(
        MotivonautColors.QuoteTextGradientStart,
        MotivonautColors.QuoteTextGradientMiddle,
        MotivonautColors.QuoteTextGradientEnd
    )
)
