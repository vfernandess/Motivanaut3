package com.voidx.motivanaut.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class UnsplashPhotoDto(
    val id: String,
    val urls: UnsplashUrlsDto,
    val user: UnsplashUserDto
)

@Serializable
data class UnsplashUrlsDto(
    val regular: String
)

@Serializable
data class UnsplashUserDto(
    val name: String
)
