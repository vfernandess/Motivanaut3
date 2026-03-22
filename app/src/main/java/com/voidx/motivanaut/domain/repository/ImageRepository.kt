package com.voidx.motivanaut.domain.repository

import com.voidx.motivanaut.domain.model.UnsplashImage

interface ImageRepository {
    suspend fun getRandomImages(count: Int): List<UnsplashImage>
}
