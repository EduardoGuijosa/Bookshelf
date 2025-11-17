package com.example.bookshelf.model.api

import com.google.gson.annotations.SerializedName

// Contiene enlaces a miniaturas; nos interesa 'thumbnail'
data class ImageLinks(
    @SerializedName("smallThumbnail") val smallThumbnail: String? = null,
    @SerializedName("thumbnail") val thumbnail: String? = null
)
