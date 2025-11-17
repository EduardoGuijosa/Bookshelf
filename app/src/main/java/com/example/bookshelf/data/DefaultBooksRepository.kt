package com.example.bookshelf.data

import com.example.bookshelf.model.Book
import com.example.bookshelf.network.BooksApiService
import java.io.IOException
import retrofit2.HttpException

// Implementación del repositorio que delega a BooksApiService y mapea la respuesta al modelo Book.
class DefaultBooksRepository(
    private val service: BooksApiService
) : BooksRepository {

    // Realiza la búsqueda y transforma Volume -> Book
    override suspend fun getBooks(query: String): List<Book> {
        // Llamada de red: searchBooks. Pueden lanzarse IOException o HttpException.
        val response = service.searchBooks(query)
        val items = response.items ?: return emptyList()

        // Mapea cada Volume (respuesta de API) a nuestro modelo Book
        return items.mapNotNull { volume ->
            val info = volume.volumeInfo
            if (info == null) return@mapNotNull null
            val thumb = info.imageLinks?.thumbnail ?: info.imageLinks?.smallThumbnail ?: ""
            // Reemplaza "http:" por "https:" si hace falta para que Coil pueda cargar
            val secureThumb = if (thumb.startsWith("http:")) thumb.replaceFirst("http:", "https:") else thumb
            Book(
                id = volume.id,
                title = info.title ?: "No title",
                authors = info.authors ?: emptyList(),
                description = info.description ?: "",
                thumbnailUrl = secureThumb
            )
        }
    }

    // Obtiene un libro por id y lo mapea
    override suspend fun getBookById(id: String): Book? {
        val volume = service.getBookById(id)
        val info = volume.volumeInfo ?: return null
        val thumb = info.imageLinks?.thumbnail ?: info.imageLinks?.smallThumbnail ?: ""
        val secureThumb = if (thumb.startsWith("http:")) thumb.replaceFirst("http:", "https:") else thumb
        return Book(
            id = volume.id,
            title = info.title ?: "No title",
            authors = info.authors ?: emptyList(),
            description = info.description ?: "",
            thumbnailUrl = secureThumb
        )
    }
}
