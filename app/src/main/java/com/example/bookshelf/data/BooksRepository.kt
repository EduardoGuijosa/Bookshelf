package com.example.bookshelf.data

import com.example.bookshelf.model.Book

// Interfaz para la capa de datos. Permite intercambiar implementaciones (p. ej. fake para tests)
interface BooksRepository {
    // Obtiene una lista de Book a partir de un término de búsqueda
    suspend fun getBooks(query: String): List<Book>

    // Obtiene detalles de un libro por id (opcional)
    suspend fun getBookById(id: String): Book?
}
