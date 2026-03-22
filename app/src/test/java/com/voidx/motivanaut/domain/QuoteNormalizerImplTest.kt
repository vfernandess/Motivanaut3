package com.voidx.motivanaut.domain

import com.voidx.motivanaut.domain.model.Quote
import org.junit.Assert.assertEquals
import org.junit.Test

class QuoteNormalizerImplTest {

    private val normalizer = QuoteNormalizerImpl()

    @Test
    fun `splits text and author on separator`() {
        val quote = Quote(id = "1", text = "Be yourself. @ -Oscar Wilde", author = "")
        val result = normalizer.normalize(quote)
        assertEquals("Be yourself.", result.text)
        assertEquals("Oscar Wilde", result.author)
    }

    @Test
    fun `returns quote unchanged when separator absent`() {
        val quote = Quote(id = "2", text = "Just a quote", author = "")
        val result = normalizer.normalize(quote)
        assertEquals(quote, result)
    }

    @Test
    fun `trims whitespace from both parts`() {
        val quote = Quote(id = "3", text = "  Hello world  @ -  Jane Doe  ", author = "")
        val result = normalizer.normalize(quote)
        assertEquals("Hello world", result.text)
        assertEquals("Jane Doe", result.author)
    }

    @Test
    fun `uses only first split when multiple separators present`() {
        val quote = Quote(id = "4", text = "A @ -B @ -C", author = "")
        val result = normalizer.normalize(quote)
        assertEquals("A", result.text)
        assertEquals("B @ -C", result.author)
    }

    @Test
    fun `blank author after split becomes empty string`() {
        val quote = Quote(id = "5", text = "Some text @ -", author = "")
        val result = normalizer.normalize(quote)
        assertEquals("Some text", result.text)
        assertEquals("", result.author)
    }
}
