package com.example.bookshelf.data

import com.example.bookshelf.network.BooksApiService
import com.example.bookshelf.data.DefaultBooksRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Implementación concreta del AppContainer que crea Retrofit y el repositorio.
// Las propiedades se crean perezosamente (lazy) para compartir una sola instancia.
class DefaultAppContainer : AppContainer {

    // URL base de Google Books API
    private val BASE_URL = "https://www.googleapis.com/books/v1/"

    // OkHttpClient básico (se puede configurar timeouts, logging, interceptors, etc.)
    private val okHttpClient: OkHttpClient = OkHttpClient.Builder().build()

    // Instancia de Retrofit configurada con Gson
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Servicio Retrofit, creado perezosamente
    private val retrofitService: BooksApiService by lazy {
        retrofit.create(BooksApiService::class.java)
    }

    // Repositorio que será usado por ViewModels. Comparte la instancia en toda la app.
    override val booksRepository: BooksRepository by lazy {
        DefaultBooksRepository(retrofitService)
    }
}
