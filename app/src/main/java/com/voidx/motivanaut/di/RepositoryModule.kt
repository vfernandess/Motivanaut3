package com.voidx.motivanaut.di

import com.voidx.motivanaut.data.repository.ImageRepositoryImpl
import com.voidx.motivanaut.data.repository.QuoteRepositoryImpl
import com.voidx.motivanaut.domain.QuoteNormalizer
import com.voidx.motivanaut.domain.QuoteNormalizerImpl
import com.voidx.motivanaut.domain.repository.ImageRepository
import com.voidx.motivanaut.domain.repository.QuoteRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindQuoteRepository(impl: QuoteRepositoryImpl): QuoteRepository

    @Binds
    abstract fun bindImageRepository(impl: ImageRepositoryImpl): ImageRepository

    @Binds
    abstract fun bindQuoteNormalizer(impl: QuoteNormalizerImpl): QuoteNormalizer
}
