package com.carlos.divinekey.data.dto

import com.carlos.divinekey.domain.model.Verse
import kotlinx.serialization.Serializable

@Serializable
data class VerseDto(
    val id: Int,
    val libro: String,
    val capitulo: Int,
    val versiculos: String,
    val texto: String
)

fun VerseDto.toDomain() = Verse(
    id = id,
    book = libro,
    chapter = capitulo,
    verses = versiculos,
    text = texto
)
