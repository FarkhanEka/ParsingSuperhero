package com.example.project4_parsingapi_superhero.data.mapper

import com.example.project4_parsingapi_superhero.data.model.HeroResponseDto
import com.example.project4_parsingapi_superhero.domain.model.AboutHero

fun HeroResponseDto.toDomain(): AboutHero {
    return AboutHero(
        id = this.id?.toIntOrNull(),
        name = this.name,
        intelligence = powerstats?.intelligence,
        strength = powerstats?.strength,
        speed = powerstats?.speed,
        durability = powerstats?.durability,
        power = powerstats?.power,
        combat = powerstats?.combat,
        gender = appearance?.gender,
        race = appearance?.race,
        height = appearance?.height,
        weight = appearance?.weight,
        url = image?.url
    )
}