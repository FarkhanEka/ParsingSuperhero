package com.example.project4_parsingapi_superhero.data.model

data class HeroResponseDto(
    val id: String ?= null,
    val name: String ?= null,
    val powerstats : PowerStatsDto ?= null,
    val appearance : AppearanceDto ?= null,
    val image: UrlDto ?= null
)

data class  PowerStatsDto(
    val intelligence: String ?= null,
    val strength: String ?= null,
    val speed: String ?= null,
    val durability: String ?= null,
    val power: String ?= null,
    val combat: String ?= null
)

data class AppearanceDto(
    val gender: String ?= null,
    val race: String ?= null,
    val height: List<String> ?= null,
    val weight: List<String> ?= null
)

data class UrlDto(
    val url: String ?= null
)
