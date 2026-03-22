package com.voidx.motivanaut.feature.share

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.voidx.motivanaut.R
import com.voidx.motivanaut.core.arch.compose.ext.OnEffect
import com.voidx.motivanaut.core.designsystem.MotivonautColors
import com.voidx.motivanaut.core.designsystem.MotivonautTextStyles

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShareScreen(
    quoteId: String,
    imageUrl: String,
    onNavigateBack: () -> Unit,
    viewModel: ShareViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(quoteId) {
        viewModel.dispatch(ShareCommand.LoadQuote(quoteId, imageUrl))
    }

    OnEffect(viewModel.sideEffect) { effect ->
        when (effect) {
            is ShareSideEffect.LaunchShareIntent ->
                ShareHelper.share(context, effect.platform, effect.imageUri)
        }
    }

    ModalBottomSheet(
        onDismissRequest = onNavigateBack,
        sheetState = sheetState,
        modifier = Modifier
            .fillMaxSize()
            .drawWithCache {
                val gradient = Brush.verticalGradient(
                    colors = listOf(
                        MotivonautColors.QuoteGradientTop,
                        MotivonautColors.QuoteGradientMiddle,
                        MotivonautColors.QuoteGradientBottom,
                        MotivonautColors.QuoteGradientFade
                    ),
                    startY = 0f,
                    endY = size.height
                )
                onDrawBehind { drawRect(gradient) }
            },
        scrimColor = MotivonautColors.BackgroundScrim,
        containerColor = Color.Transparent,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            // Quote preview
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                if (imageUrl.isNotEmpty()) {
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MotivonautColors.BackgroundScrim)
                )
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = MotivonautColors.White
                    )
                }
                state.quote?.let { quote ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "\"${quote.text}\"",
                            style = MotivonautTextStyles.ShareQuote,
                            color = MotivonautColors.White,
                            textAlign = TextAlign.Center,
                            maxLines = 5,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            quote.author,
                            style = MotivonautTextStyles.ShareAuthor,
                            color = MotivonautColors.BrandCyan,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Share buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SharePlatformButton(
                    iconRes = R.drawable.ic_whatsapp,
                    label = "WhatsApp",
                    onClick = { viewModel.dispatch(ShareCommand.ShareTo(SharePlatform.WHATSAPP)) }
                )
                SharePlatformButton(
                    iconRes = R.drawable.ic_instagram,
                    label = "Instagram",
                    onClick = { viewModel.dispatch(ShareCommand.ShareTo(SharePlatform.INSTAGRAM)) }
                )
                SharePlatformButton(
                    iconRes = R.drawable.ic_tiktok,
                    label = "TikTok",
                    onClick = { viewModel.dispatch(ShareCommand.ShareTo(SharePlatform.TIKTOK)) }
                )
            }

            Spacer(Modifier.navigationBarsPadding())
        }
    }
}

@Composable
private fun SharePlatformButton(
    @DrawableRes iconRes: Int,
    label: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(8.dp)
    ) {
        Image(
            painter = painterResource(iconRes),
            contentDescription = label,
            modifier = Modifier.size(48.dp)
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = label,
            style = MotivonautTextStyles.HintLabel,
            color = MotivonautColors.White80
        )
    }
}
