package com.voidx.motivanaut.feature.share

import android.content.Context
import android.graphics.Bitmap
import androidx.core.content.FileProvider
import com.voidx.motivanaut.core.arch.SideEffectInteractor
import com.voidx.motivanaut.domain.usecase.GetQuoteByIdUseCase
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject

class ShareInteractor @Inject constructor(
    private val getQuoteByIdUseCase: GetQuoteByIdUseCase,
    @ApplicationContext private val context: Context
) : SideEffectInteractor<ShareState, ShareCommand, ShareEffect, ShareSideEffect>() {

    override suspend fun invoke(state: ShareState, command: ShareCommand): Flow<ShareEffect> = flow {
        when (command) {
            is ShareCommand.LoadQuote -> {
                emit(ShareEffect.Loading)
                try {
                    val quote = getQuoteByIdUseCase(command.quoteId)
                    if (quote != null) {
                        emit(ShareEffect.QuoteLoaded(quote, command.imageUrl))
                    } else {
                        emit(ShareEffect.Error("Quote not found"))
                    }
                } catch (e: Exception) {
                    emit(ShareEffect.Error(e.message ?: "Unknown error"))
                }
            }
            is ShareCommand.CaptureScreenshot -> {
                try {
                    val file = File(context.cacheDir, "share_image.png")
                    FileOutputStream(file).use { command.bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
                    val uri = FileProvider.getUriForFile(
                        context,
                        "${context.packageName}.provider",
                        file
                    )
                    emit(ShareEffect.ScreenshotCaptured(uri))
                } catch (e: Exception) {
                    emit(ShareEffect.Error(e.message ?: "Failed to capture screenshot"))
                }
            }
            is ShareCommand.ShareTo -> {
                val uri = state.capturedImageUri
                if (uri != null) {
                    val effect = ShareEffect.ScreenshotCaptured(uri)
                    emit(effect sendSideEffect ShareSideEffect.LaunchShareIntent(command.platform, uri))
                } else {
                    emit(ShareEffect.Error("No screenshot captured"))
                }
            }
        }
    }
}
