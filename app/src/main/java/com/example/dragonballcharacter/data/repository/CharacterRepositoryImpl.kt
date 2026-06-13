package com.example.dragonballcharacter.data.repository

import com.example.dragonballcharacter.data.local.CharacterDao
import com.example.dragonballcharacter.data.mapper.toDomain
import com.example.dragonballcharacter.data.mapper.toEntity
import com.example.dragonballcharacter.data.remote.DragonBallApiService
import com.example.dragonballcharacter.domain.repository.CharacterRepository
import com.example.dragonballcharacter.util.Resource
import com.example.dragonballcharacter.domain.model.Character
import com.example.dragonballcharacter.util.networkBoundResource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class CharacterRepositoryImpl @Inject constructor(
    private val api: DragonBallApiService,
    private val dao: CharacterDao
) : CharacterRepository {

    override fun getCharacters(): Flow<Resource<List<Character>>> =
        networkBoundResource(
            query = { dao.getAllCharacters().map { list -> list.map { it.toDomain() } } },
            fetch = { api.getCharacters().items },
            saveFetchResult = { dtos ->
                dao.clearAll()
                dao.upsertAll(dtos.map { it.toEntity() })
            },
            shouldFetch = { cachedList -> cachedList.isEmpty() }
        )

    override fun getCharacterById(id: Int): Flow<Resource<Character?>> =
        networkBoundResource(
            query = { dao.getCharacterById(id).map { it?.toDomain() } },
            fetch = { api.getCharacterById(id) },
            saveFetchResult = { dto -> dao.upsertAll(listOf(dto.toEntity())) },
            shouldFetch = { it == null }
        )
}
