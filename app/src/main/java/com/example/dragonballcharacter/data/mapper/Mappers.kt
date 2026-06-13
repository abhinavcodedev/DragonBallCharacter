package com.example.dragonballcharacter.data.mapper

import com.example.dragonballcharacter.data.local.CharacterEntity
import com.example.dragonballcharacter.data.remote.CharacterDto
import com.example.dragonballcharacter.domain.model.Character


fun CharacterDto.toEntity() = CharacterEntity(
    id = id, name = name, ki = ki, maxKi = maxKi,
    race = race, gender = gender, description = description,
    image = image, affiliation = affiliation
)

fun CharacterEntity.toDomain() = Character(
    id = id, name = name, ki = ki, maxKi = maxKi,
    race = race, gender = gender, description = description,
    image = image, affiliation = affiliation
)
