package com.voidx.motivanaut.feature.quote

import android.net.Uri
import com.voidx.motivanaut.domain.model.Quote
import com.voidx.motivanaut.domain.model.UnsplashImage
import com.voidx.motivanaut.feature.quote.presentation.*
import io.mockk.mockk
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for QuoteReducer
 */
class QuoteReducerTest {

    private lateinit var reducer: QuoteReducer

    @Before
    fun setUp() {
        reducer = QuoteReducer()
    }

    @Test
    fun `initial state should have default values`() {
        val initialState = reducer.state.value
        
        assertTrue(initialState.quotes.isEmpty())
        assertTrue(initialState.images.isEmpty())
        assertEquals(0, initialState.currentIndex)
        assertFalse(initialState.isLoading)
        assertNull(initialState.error)
    }

    @Test
    fun `Loading effect should set loading true and clear error`() {
        val currentState = QuoteState(
            quotes = listOf(Quote("1", "Test", "Author")),
            isLoading = false,
            error = QuoteError.Message("Previous error")
        )

        val result = reducer.reduce(QuoteEffect.Loading, currentState)

        assertTrue(result.isLoading)
        assertNull(result.error)
        // Should preserve quotes
        assertEquals(1, result.quotes.size)
    }

    @Test
    fun `DeckLoaded effect should update quotes, images, reset index and loading`() {
        val currentState = QuoteState(isLoading = true, error = QuoteError.Message("Previous error"))
        val quotes = listOf(
            Quote("1", "Quote 1", "Author 1"),
            Quote("2", "Quote 2", "Author 2")
        )
        val images = listOf(
            UnsplashImage("img1", "url1", "Photographer 1"),
            UnsplashImage("img2", "url2", "Photographer 2")
        )

        val result = reducer.reduce(QuoteEffect.DeckLoaded(quotes, images), currentState)

        assertFalse(result.isLoading)
        assertNull(result.error)
        assertEquals(quotes, result.quotes)
        assertEquals(images, result.images)
        assertEquals(0, result.currentIndex)
    }

    @Test
    fun `Error effect should set error and stop loading`() {
        val currentState = QuoteState(
            isLoading = true,
            quotes = listOf(Quote("1", "Test", "Author"))
        )

        val result = reducer.reduce(QuoteEffect.Error(QuoteError.Message("Network error")), currentState)

        assertFalse(result.isLoading)
        assertTrue(result.error is QuoteError.Message)
        assertEquals("Network error", (result.error as QuoteError.Message).value)
        // Should preserve quotes
        assertEquals(1, result.quotes.size)
    }

    @Test
    fun `Error effect with Generic error should set generic error`() {
        val currentState = QuoteState(isLoading = true)

        val result = reducer.reduce(QuoteEffect.Error(QuoteError.Generic), currentState)

        assertFalse(result.isLoading)
        assertTrue(result.error is QuoteError.Generic)
    }

    @Test
    fun `IndexAdvanced effect should update currentIndex`() {
        val currentState = QuoteState(
            quotes = listOf(
                Quote("1", "Quote 1", "Author 1"),
                Quote("2", "Quote 2", "Author 2"),
                Quote("3", "Quote 3", "Author 3")
            ),
            currentIndex = 0
        )

        val result = reducer.reduce(QuoteEffect.IndexAdvanced(1), currentState)

        assertEquals(1, result.currentIndex)
        assertEquals(3, result.quotes.size)
    }

    @Test
    fun `IndexAdvanced should preserve other state properties`() {
        val quotes = listOf(Quote("1", "Test", "Author"))
        val images = listOf(UnsplashImage("id", "url", "photographer"))
        val currentState = QuoteState(
            quotes = quotes,
            images = images,
            isLoading = false,
            error = null,
            currentIndex = 0
        )

        val result = reducer.reduce(QuoteEffect.IndexAdvanced(2), currentState)

        assertEquals(quotes, result.quotes)
        assertEquals(images, result.images)
        assertFalse(result.isLoading)
        assertNull(result.error)
        assertEquals(2, result.currentIndex)
    }

    @Test
    fun `multiple effects in sequence should update state correctly`() {
        var state = reducer.state.value

        // 1. Loading
        state = reducer.reduce(QuoteEffect.Loading, state)
        assertTrue(state.isLoading)

        // 2. Deck loaded
        val quotes = listOf(Quote("1", "Test", "Author"))
        val images = listOf(UnsplashImage("id", "url", "photographer"))
        state = reducer.reduce(QuoteEffect.DeckLoaded(quotes, images), state)
        assertFalse(state.isLoading)
        assertEquals(1, state.quotes.size)

        // 3. Index advanced
        state = reducer.reduce(QuoteEffect.IndexAdvanced(0), state)
        assertEquals(0, state.currentIndex)
    }

    // Tests for computed properties

    @Test
    fun `currentQuote should return quote at currentIndex`() {
        val quotes = listOf(
            Quote("1", "Quote 1", "Author 1"),
            Quote("2", "Quote 2", "Author 2")
        )
        val state = QuoteState(quotes = quotes, currentIndex = 1)

        assertEquals(quotes[1], state.currentQuote)
    }

    @Test
    fun `currentQuote should return null when index out of bounds`() {
        val state = QuoteState(quotes = emptyList(), currentIndex = 0)

        assertNull(state.currentQuote)
    }

    @Test
    fun `currentImage should return image at currentIndex`() {
        val images = listOf(
            UnsplashImage("img1", "url1", "Photographer 1"),
            UnsplashImage("img2", "url2", "Photographer 2")
        )
        val state = QuoteState(images = images, currentIndex = 0)

        assertEquals(images[0], state.currentImage)
    }

    @Test
    fun `deckSize should return minimum of quotes and images size`() {
        val quotes = listOf(Quote("1", "Q1", "A1"), Quote("2", "Q2", "A2"), Quote("3", "Q3", "A3"))
        val images = listOf(UnsplashImage("img1", "url1", "P1"), UnsplashImage("img2", "url2", "P2"))

        val state = QuoteState(quotes = quotes, images = images)

        assertEquals(2, state.deckSize)
    }

    @Test
    fun `contentPhase should be Loading when loading and empty quotes`() {
        val state = QuoteState(isLoading = true, quotes = emptyList())

        assertTrue(state.contentPhase is QuoteContentPhase.Loading)
    }

    @Test
    fun `contentPhase should be Error when error and empty quotes`() {
        val state = QuoteState(error = QuoteError.Message("Error"), quotes = emptyList())

        assertTrue(state.contentPhase is QuoteContentPhase.Error)
    }

    @Test
    fun `contentPhase should be Empty when no quotes or images`() {
        val state = QuoteState(quotes = emptyList(), images = emptyList())

        assertTrue(state.contentPhase is QuoteContentPhase.Empty)
    }

    @Test
    fun `contentPhase should be Loaded when quotes and images exist`() {
        val quotes = listOf(Quote("1", "Quote", "Author"))
        val images = listOf(UnsplashImage("id", "url", "photographer"))
        val state = QuoteState(quotes = quotes, images = images)

        assertTrue(state.contentPhase is QuoteContentPhase.Loaded)
    }

    @Test
    fun `SharingStarted effect should set shareButtonState to Loading`() {
        val currentState = QuoteState()

        val result = reducer.reduce(QuoteEffect.SharingStarted, currentState)

        assertTrue(result.shareButtonState is ShareButtonState.Loading)
    }

    @Test
    fun `SharingReadySignal effect should set shareButtonState to Ready with uri`() {
        val uri = mockk<Uri>()
        val currentState = QuoteState(shareButtonState = ShareButtonState.Loading)

        val result = reducer.reduce(QuoteEffect.SharingReadySignal(uri), currentState)

        assertTrue(result.shareButtonState is ShareButtonState.Ready)
        assertEquals(uri, (result.shareButtonState as ShareButtonState.Ready).uri)
    }

    @Test
    fun `SharingComplete effect should reset shareButtonState to Idle`() {
        val uri = mockk<Uri>()
        val currentState = QuoteState(shareButtonState = ShareButtonState.Ready(uri))

        val result = reducer.reduce(QuoteEffect.SharingComplete, currentState)

        assertTrue(result.shareButtonState is ShareButtonState.Idle)
    }
}
