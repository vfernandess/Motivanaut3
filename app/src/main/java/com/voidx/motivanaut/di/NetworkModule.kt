package com.voidx.motivanaut.di

import com.voidx.motivanaut.data.remote.AppJson
import com.voidx.motivanaut.data.remote.HttpClientProvider
import com.voidx.motivanaut.data.remote.UnsplashApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideJson(): Json = AppJson

    @Provides
    @Singleton
    fun provideHttpClient(json: Json): HttpClient = HttpClientProvider.create(json)

    @Provides
    @Singleton
    fun provideUnsplashApi(client: HttpClient): UnsplashApi = UnsplashApi(client)
}
