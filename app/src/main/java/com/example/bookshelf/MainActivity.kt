package com.example.bookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelf.ui.theme.screens.HomeScreen
import com.example.bookshelf.ui.theme.BookshelfTheme
import com.example.bookshelf.ui.theme.screens.HomeScreen
import com.example.bookshelf.viewmodel.BooksViewModel

// MainActivity que inicia la UI y obtiene el ViewModel usando el Factory definido
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BookshelfTheme {
                // Obtiene el ViewModel usando el Factory que inyecta el repositorio desde Application.container
                val viewModel: BooksViewModel = viewModel(factory = BooksViewModel.Factory)

                // Llama al HomeScreen con el estado y la acción de reintento
                HomeScreen(
                    booksUiState = viewModel.booksUiState,
                    retryAction = { viewModel.getBooks("android") } // reintenta con la query 'android'
                )
            }
        }
    }
}

