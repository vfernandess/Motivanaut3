package com.voidx.motivanaut.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import javax.inject.Inject

class UnsplashApi @Inject constructor(private val client: HttpClient) {
    suspend fun getCollectionPhotos(count: Int): List<UnsplashPhotoDto> =
        client.get("/collections/$FEATURED_COLLECTION_ID/photos") {
            parameter("page", 1)
            parameter("per_page", count)
        }.body()

    private companion object {
        const val FEATURED_COLLECTION_ID = "317099"
    }
}
