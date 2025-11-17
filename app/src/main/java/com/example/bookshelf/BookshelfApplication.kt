package com.example.bookshelf

import android.app.Application
import com.example.bookshelf.data.AppContainer
import com.example.bookshelf.data.DefaultAppContainer

// Clase Application personalizada que inicializa el contenedor de dependencias
class BookshelfApplication : Application() {
    // Contenedor de dependencias accesible globalmente (lateinit para inicializar en onCreate)
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        // Inicializa el contenedor por defecto con Retrofit, repositorio, etc.
        container = DefaultAppContainer()
    }
}
