package com.carlos.divinekey.domain.model

data class Verse(
    val id: Int,
    val book: String,
    val chapter: Int,
    val verses: String,
    val text: String
) {
    // La cita se arma aquí, no se guarda escrita en el JSON
    val reference: String
        get() = "$book $chapter, $verses"
}