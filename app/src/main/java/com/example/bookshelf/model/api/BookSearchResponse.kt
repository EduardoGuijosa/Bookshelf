package com.example.bookshelf.model.api

import com.google.gson.annotations.SerializedName

// Representa la respuesta de searchBooks: contiene 'items' que son Volumes
data class BookSearchResponse(
    @SerializedName("items") val items: List<Volume>? = null
)
