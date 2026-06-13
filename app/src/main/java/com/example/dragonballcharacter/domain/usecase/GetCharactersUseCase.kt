package com.example.dragonballcharacter.domain.usecase

import com.example.dragonballcharacter.domain.repository.CharacterRepository
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    operator fun invoke() = repository.getCharacters()
}
