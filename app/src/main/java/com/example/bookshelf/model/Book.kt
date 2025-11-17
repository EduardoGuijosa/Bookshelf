package com.example.bookshelf.model

// Modelo simple para la UI: título, autores (lista), descripción corta y URL de miniatura.
data class Book(
    val id: String,
    val title: String,
    val authors: List<String> = emptyList(),
    val description: String = "",
    val thumbnailUrl: String = "" // http o https (lo convertimos a https si hace falta)
)
