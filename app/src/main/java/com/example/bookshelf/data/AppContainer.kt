package com.example.bookshelf.data

//  AppContainer
// Esta interfaz define las dependencias principales que el resto de la
// aplicación podrá usar.
// Sirve como un "contenedor" o "proveedor de dependencias", permitiendo
// que ViewModels y otras clases accedan al repositorio de datos sin tener
// que crearlo manualmente.

interface AppContainer {

    // booksRepository: expone una instancia de BooksRepository.
    // Cualquier clase que use AppContainer podrá acceder al repositorio.
    val booksRepository: BooksRepository
}

