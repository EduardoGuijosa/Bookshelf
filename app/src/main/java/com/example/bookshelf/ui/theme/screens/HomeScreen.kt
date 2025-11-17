package com.example.bookshelf.ui.theme.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bookshelf.model.Book

@Composable
fun HomeScreen(
    booksUiState: com.example.bookshelf.viewmodel.BooksUiState,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(8.dp)
) {
    when (booksUiState) {
        is com.example.bookshelf.viewmodel.BooksUiState.Loading -> LoadingScreen(modifier)
        is com.example.bookshelf.viewmodel.BooksUiState.Success -> {
            BooksGridScreen(
                books = booksUiState.books,
                modifier = modifier,
                contentPadding = contentPadding
            )
        }
        else -> ErrorScreen(retryAction, modifier)
    }
}

@Composable
fun BooksGridScreen(
    books: List<Book>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(8.dp)
) {
    // Grid vertical con 2 columnas (similar a la cuadrícula de Amphibians)
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = contentPadding,
        modifier = modifier
    ) {
        items(books, key = { it.id }) { book ->
            BookCard(book = book, modifier = Modifier.padding(8.dp))
        }
    }
}
