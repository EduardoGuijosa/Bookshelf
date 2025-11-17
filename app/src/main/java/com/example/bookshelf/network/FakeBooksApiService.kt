package com.example.bookshelf.network


import com.example.bookshelf.model.api.BookSearchResponse
import com.example.bookshelf.model.api.Volume
import com.example.bookshelf.model.api.VolumeInfo
import com.example.bookshelf.model.api.ImageLinks

// Implementación falsa de BooksApiService para tests
class FakeBooksApiService : BooksApiService {
    override suspend fun searchBooks(query: String): BookSearchResponse {
        val volume = Volume(
            id = "fake1",
            volumeInfo = VolumeInfo(
                title = "Fake Book",
                authors = listOf("Autor F"),
                description = "Descripción fake",
                imageLinks = ImageLinks(thumbnail = "https://example.com/image.jpg")
            )
        )
        return BookSearchResponse(items = listOf(volume))
    }

    override suspend fun getBookById(id: String): Volume {
        return Volume(
            id = "fake1",
            volumeInfo = VolumeInfo(
                title = "Fake Book",
                authors = listOf("Autor F"),
                description = "Descripción fake",
                imageLinks = ImageLinks(thumbnail = "https://example.com/image.jpg")
            )
        )
    }
}
