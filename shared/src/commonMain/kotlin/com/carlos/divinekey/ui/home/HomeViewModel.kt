package com.carlos.divinekey.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.carlos.divinekey.domain.model.Verse
import com.carlos.divinekey.domain.repository.VerseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: VerseRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var verses: List<Verse> = emptyList()
    private var index = 0

    init {
        loadVerses()
    }

    private fun loadVerses() {
        viewModelScope.launch {
            try {
                // Se barajan al abrir la app: así el primero es aleatorio
                // y Anterior/Siguiente siguen un orden coherente
                verses = repository.getVerses().shuffled()
                _uiState.update { it.copy(verse = verses.firstOrNull(), isLoading = false) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = "No se pudieron cargar los versículos")
                }
            }
        }
    }

    fun onEvent(event: HomeEvent) {
        if (verses.isEmpty()) return
        index = when (event) {
            HomeEvent.Next -> (index + 1) % verses.size
            HomeEvent.Previous -> (index - 1 + verses.size) % verses.size
        }
        _uiState.update { it.copy(verse = verses[index]) }
    }
}