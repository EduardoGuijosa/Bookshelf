package com.example.bookshelf.model.api

import com.google.gson.annotations.SerializedName

// Información interna del volume (título, autores, descripción, imageLinks...)
data class VolumeInfo(
    @SerializedName("title") val title: String? = null,
    @SerializedName("authors") val authors: List<String>? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("imageLinks") val imageLinks: ImageLinks? = null
)
