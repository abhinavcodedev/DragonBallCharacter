package com.example.dragonballcharacter.domain.usecase

import com.example.dragonballcharacter.domain.repository.CharacterRepository
import javax.inject.Inject

class GetCharacterDetailUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    operator fun invoke(id: Int) = repository.getCharacterById(id)
}
