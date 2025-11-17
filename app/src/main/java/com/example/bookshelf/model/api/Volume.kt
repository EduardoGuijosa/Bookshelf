package com.example.bookshelf.model.api

import com.google.gson.annotations.SerializedName

// Representa un volume (objeto principal de 'items')
data class Volume(
    @SerializedName("id") val id: String,
    @SerializedName("volumeInfo") val volumeInfo: VolumeInfo? = null
)
