package com.carlos.divinekey.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.carlos.divinekey.data.repository.VerseRepositoryImpl

@Composable
fun HomeRoute() {
    // Sin librería de inyección de dependencias por ahora: creamos el repo aquí
    val viewModel = viewModel { HomeViewModel(VerseRepositoryImpl()) }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent
    )
}