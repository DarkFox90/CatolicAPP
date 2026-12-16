package com.carlos.divinekey.ui.home

import com.carlos.divinekey.domain.model.Verse

data class HomeUiState(
    val verse: Verse? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)