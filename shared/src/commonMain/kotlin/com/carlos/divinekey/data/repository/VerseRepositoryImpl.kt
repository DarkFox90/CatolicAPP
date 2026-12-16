package com.carlos.divinekey.data.repository

import com.carlos.divinekey.data.dto.VerseDto
import com.carlos.divinekey.data.dto.toDomain
import com.carlos.divinekey.domain.model.Verse
import com.carlos.divinekey.domain.repository.VerseRepository
import divinekey.shared.generated.resources.Res
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi

class VerseRepositoryImpl : VerseRepository {

    private val json = Json { ignoreUnknownKeys = true }

    @OptIn(ExperimentalResourceApi::class)
    override suspend fun getVerses(): List<Verse> {
        val content = Res.readBytes("files/versiculos.json").decodeToString()
        return json.decodeFromString<List<VerseDto>>(content).map { it.toDomain() }
    }
}