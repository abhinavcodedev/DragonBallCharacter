package com.example.dragonballcharacter.domain.repository

import com.example.dragonballcharacter.domain.model.Character
import com.example.dragonballcharacter.util.Resource
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getCharacters(): Flow<Resource<List<com.example.dragonballcharacter.domain.model.Character>>>
    fun getCharacterById(id: Int): Flow<Resource<Character?>>
}
