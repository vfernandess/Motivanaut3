package com.voidx.motivanaut.domain.usecase

import com.voidx.motivanaut.domain.model.UnsplashImage
import com.voidx.motivanaut.domain.repository.ImageRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetBackgroundImagesUseCase @Inject constructor(
    private val repository: ImageRepository
) {
    suspend operator fun invoke(count: Int = 6): List<UnsplashImage> =
        repository.getRandomImages(count)
}
