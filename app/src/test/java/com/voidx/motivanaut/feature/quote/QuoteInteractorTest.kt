package com.voidx.motivanaut.feature.quote

import android.graphics.Bitmap
import android.net.Uri
import app.cash.turbine.test
import com.voidx.motivanaut.domain.model.Quote
import com.voidx.motivanaut.domain.model.UnsplashImage
import com.voidx.motivanaut.feature.quote.business.FetchQuoteDeckUseCase
import com.voidx.motivanaut.feature.quote.business.QuoteInteractor
import com.voidx.motivanaut.feature.quote.business.QuoteDeck
import com.voidx.motivanaut.feature.quote.presentation.*
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for QuoteInteractor
 */
@OptIn(ExperimentalCoroutinesApi::class)
class QuoteInteractorTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var fetchQuoteDeckUseCase: FetchQuoteDeckUseCase
    private lateinit var prepareShareImageUseCase: com.voidx.motivanaut.feature.quote.business.PrepareShareImageUseCase
    private lateinit var interactor: QuoteInteractor

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        fetchQuoteDeckUseCase = mockk()
        prepareShareImageUseCase = mockk()
        interactor = QuoteInteractor(fetchQuoteDeckUseCase, prepareShareImageUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `Load should emit Loading then DeckLoaded on success`() = runTest {
        val quotes = listOf(Quote("1", "Test quote", "Author"))
        val images = listOf(UnsplashImage("id", "url", "photographer"))
        val deck = QuoteDeck(quotes, images)
        
        coEvery { fetchQuoteDeckUseCase() } returns deck

        val state = QuoteState()
        val flow = interactor.invoke(state, QuoteCommand.Load)

        flow.test {
            // First emission: Loading
            val loadingEffect = awaitItem()
            assertTrue(loadingEffect is QuoteEffect.Loading)

            // Second emission: DeckLoaded
            val loadedEffect = awaitItem()
            assertTrue(loadedEffect is QuoteEffect.DeckLoaded)
            loadedEffect as QuoteEffect.DeckLoaded
            assertEquals(quotes, loadedEffect.quotes)
            assertEquals(images, loadedEffect.images)

            awaitComplete()
        }
    }

    @Test
    fun `Load should not emit when deck already exists`() = runTest {
        val existingQuotes = listOf(Quote("1", "Existing", "Author"))
        val existingImages = listOf(UnsplashImage("id", "url", "photographer"))
        
        val state = QuoteState(quotes = existingQuotes, images = existingImages)
        val flow = interactor.invoke(state, QuoteCommand.Load)

        flow.test {
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `Load should not emit when already loading`() = runTest {
        val state = QuoteState(isLoading = true)
        val flow = interactor.invoke(state, QuoteCommand.Load)

        flow.test {
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `Load should emit Error on failure`() = runTest {
        coEvery { fetchQuoteDeckUseCase() } throws RuntimeException("Network error")

        val state = QuoteState()
        val flow = interactor.invoke(state, QuoteCommand.Load)

        flow.test {
            assertTrue(awaitItem() is QuoteEffect.Loading)

            val errorEffect = awaitItem()
            assertTrue(errorEffect is QuoteEffect.Error)
            errorEffect as QuoteEffect.Error
            assertTrue(errorEffect.error is QuoteError.Message)
            assertEquals("Network error", (errorEffect.error as QuoteError.Message).value)

            awaitComplete()
        }
    }

    @Test
    fun `Load should emit Generic error when exception has no message`() = runTest {
        coEvery { fetchQuoteDeckUseCase() } throws RuntimeException("")

        val state = QuoteState()
        val flow = interactor.invoke(state, QuoteCommand.Load)

        flow.test {
            assertTrue(awaitItem() is QuoteEffect.Loading)
            val errorEffect = awaitItem() as QuoteEffect.Error
            assertTrue(errorEffect.error is QuoteError.Generic)
            awaitComplete()
        }
    }

    @Test
    fun `Refresh should emit Loading then DeckLoaded`() = runTest {
        val quotes = listOf(Quote("2", "Refreshed quote", "New Author"))
        val images = listOf(UnsplashImage("id2", "url2", "photographer2"))
        val deck = QuoteDeck(quotes, images)
        
        coEvery { fetchQuoteDeckUseCase() } returns deck

        val state = QuoteState()
        val flow = interactor.invoke(state, QuoteCommand.Refresh)

        flow.test {
            assertTrue(awaitItem() is QuoteEffect.Loading)
            val loadedEffect = awaitItem() as QuoteEffect.DeckLoaded
            assertEquals(quotes, loadedEffect.quotes)
            assertEquals(images, loadedEffect.images)
            awaitComplete()
        }
    }

    @Test
    fun `Refresh should not emit when already loading`() = runTest {
        val state = QuoteState(isLoading = true)
        val flow = interactor.invoke(state, QuoteCommand.Refresh)

        flow.test {
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `NextQuote should advance index when not at end`() = runTest {
        val quotes = listOf(
            Quote("1", "Quote 1", "Author 1"),
            Quote("2", "Quote 2", "Author 2"),
            Quote("3", "Quote 3", "Author 3")
        )
        val images = listOf(
            UnsplashImage("1", "url1", "P1"),
            UnsplashImage("2", "url2", "P2"),
            UnsplashImage("3", "url3", "P3")
        )
        val state = QuoteState(quotes = quotes, images = images, currentIndex = 0)

        val flow = interactor.invoke(state, QuoteCommand.NextQuote)

        flow.test {
            val effect = awaitItem()
            assertTrue(effect is QuoteEffect.IndexAdvanced)
            effect as QuoteEffect.IndexAdvanced
            assertEquals(1, effect.index)
            awaitComplete()
        }
    }

    @Test
    fun `NextQuote at end should load new deck`() = runTest {
        val existingQuotes = listOf(Quote("1", "Old quote", "Author"))
        val existingImages = listOf(UnsplashImage("old", "oldUrl", "Old photographer"))
        val newQuotes = listOf(Quote("2", "New quote", "New Author"))
        val newImages = listOf(UnsplashImage("newId", "newUrl", "newPhotographer"))
        val deck = QuoteDeck(newQuotes, newImages)
        
        coEvery { fetchQuoteDeckUseCase() } returns deck

        // State where current index is at the last quote
        val state = QuoteState(quotes = existingQuotes, images = existingImages, currentIndex = 0)

        val flow = interactor.invoke(state, QuoteCommand.NextQuote)

        flow.test {
            assertTrue(awaitItem() is QuoteEffect.Loading)
            val loadedEffect = awaitItem() as QuoteEffect.DeckLoaded
            assertEquals(newQuotes, loadedEffect.quotes)
            assertEquals(newImages, loadedEffect.images)
            awaitComplete()
        }
    }

    @Test
    fun `NextQuote should not emit when loading`() = runTest {
        val quotes = listOf(Quote("1", "Quote", "Author"))
        val images = listOf(UnsplashImage("id", "url", "photographer"))
        val state = QuoteState(quotes = quotes, images = images, currentIndex = 0, isLoading = true)

        val flow = interactor.invoke(state, QuoteCommand.NextQuote)

        flow.test {
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `ShareWithCapture should emit SharingStarted then SharingReadySignal on success`() = runTest {
        val bitmap = mockk<Bitmap>()
        val uri = mockk<Uri>()
        coEvery { prepareShareImageUseCase(bitmap) } returns uri

        val state = QuoteState()
        val flow = interactor.invoke(state, QuoteCommand.ShareWithCapture(bitmap))

        flow.test {
            assertTrue(awaitItem() is QuoteEffect.SharingStarted)
            val readyEffect = awaitItem()
            assertTrue(readyEffect is QuoteEffect.SharingReadySignal)
            assertEquals(uri, (readyEffect as QuoteEffect.SharingReadySignal).uri)
            awaitComplete()
        }
    }

    @Test
    fun `ShareWithCapture should emit SharingStarted then SharingComplete on failure`() = runTest {
        val bitmap = mockk<Bitmap>()
        coEvery { prepareShareImageUseCase(bitmap) } throws RuntimeException("IO error")

        val state = QuoteState()
        val flow = interactor.invoke(state, QuoteCommand.ShareWithCapture(bitmap))

        flow.test {
            assertTrue(awaitItem() is QuoteEffect.SharingStarted)
            assertTrue(awaitItem() is QuoteEffect.SharingComplete)
            awaitComplete()
        }
    }

    @Test
    fun `ShareComplete with Ready state should emit SharingComplete and send LaunchShareIntent side effect`() = runTest {
        val uri = mockk<Uri>()
        val state = QuoteState(shareButtonState = ShareButtonState.Ready(uri))

        val flow = interactor.invoke(state, QuoteCommand.ShareComplete)

        flow.test {
            assertTrue(awaitItem() is QuoteEffect.SharingComplete)
            awaitComplete()
        }

        interactor.sideEffect.test {
            val sideEffect = awaitItem() as QuoteSideEffect.LaunchShareIntent
            assertEquals(uri, sideEffect.uri)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `ShareComplete without Ready state should emit SharingComplete and no side effect`() = runTest {
        val state = QuoteState(shareButtonState = ShareButtonState.Idle)

        val flow = interactor.invoke(state, QuoteCommand.ShareComplete)

        flow.test {
            assertTrue(awaitItem() is QuoteEffect.SharingComplete)
            awaitComplete()
        }

        interactor.sideEffect.test {
            expectNoEvents()
            cancelAndIgnoreRemainingEvents()
        }
    }

}
