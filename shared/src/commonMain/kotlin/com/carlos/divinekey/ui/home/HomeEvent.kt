package com.carlos.divinekey.ui.home

sealed interface HomeEvent {
    data object Next : HomeEvent
    data object Previous : HomeEvent
}