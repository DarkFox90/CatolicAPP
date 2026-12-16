package com.carlos.divinekey.domain.repository

import com.carlos.divinekey.domain.model.Verse

interface VerseRepository {
    suspend fun getVerses(): List<Verse>
}