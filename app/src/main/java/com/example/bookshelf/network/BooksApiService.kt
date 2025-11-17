package com.example.bookshelf.network

import com.example.bookshelf.model.api.BookSearchResponse
import com.example.bookshelf.model.api.Volume
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

// Servicio Retrofit que describe los endpoints de Google Books API
interface BooksApiService {

    // Busca libros por query. Ejemplo: GET volumes?q=android
    @GET("volumes")
    suspend fun searchBooks(@Query("q") query: String): BookSearchResponse

    // Obtiene la información completa de un libro por su id
    @GET("volumes/{id}")
    suspend fun getBookById(@Path("id") id: String): Volume
}
