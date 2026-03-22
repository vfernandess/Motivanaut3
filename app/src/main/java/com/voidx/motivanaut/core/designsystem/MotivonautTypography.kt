package com.voidx.motivanaut.core.designsystem

import androidx.compose.material3.Typography
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val MotivonautFontFamily = FontFamily.Default

val MotivonautTypography = Typography(
    headlineSmall = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp,
        lineHeight = 36.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    labelLarge = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.5.sp
    ),
    labelSmall = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        letterSpacing = 1.2.sp
    )
)

private val QuoteShadow = Shadow(
    color = MotivonautColors.BackgroundScrim.copy(alpha = 0.29f),
    offset = Offset(0f, 12f),
    blurRadius = 32f
)

object MotivonautTextStyles {
    val QuoteDisplay = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        fontWeight = FontWeight.Bold,
        shadow = QuoteShadow
    )

    val BrandLabel = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 4.sp
    )

    val ProgressValue = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        letterSpacing = 1.sp
    )

    val ProgressDivider = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 15.sp,
        lineHeight = 20.sp
    )

    val HintLabel = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        letterSpacing = 1.6.sp
    )

    val ShareQuote = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp,
        lineHeight = 36.sp
    )

    val ShareAuthor = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 26.sp,
        shadow = QuoteShadow
    )

    val QuoteAuthor = TextStyle(
        fontFamily = MotivonautFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 1.5.sp
    )
}
