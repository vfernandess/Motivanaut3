package com.voidx.motivanaut.data.repository

import com.voidx.motivanaut.data.remote.UnsplashApi
import com.voidx.motivanaut.data.remote.UnsplashImageMapper.toDomain
import com.voidx.motivanaut.domain.model.UnsplashImage
import com.voidx.motivanaut.domain.repository.ImageRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ImageRepositoryImpl @Inject constructor(
    private val api: UnsplashApi
) : ImageRepository {
    override suspend fun getRandomImages(count: Int): List<UnsplashImage> =
        api.getCollectionPhotos(count).map { it.toDomain() }
}
