package com.voidx.motivanaut.data.remote

import com.voidx.motivanaut.domain.model.UnsplashImage

object UnsplashImageMapper {
    fun UnsplashPhotoDto.toDomain(): UnsplashImage = UnsplashImage(
        id = id,
        url = urls.regular,
        photographer = user.name
    )
}
