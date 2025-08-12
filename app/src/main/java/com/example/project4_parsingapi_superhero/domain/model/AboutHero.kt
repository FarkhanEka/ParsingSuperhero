package com.example.project4_parsingapi_superhero.domain.model

data class AboutHero(
    val id : Int ?= null,
    val name: String ?= null,
    val intelligence: String ?= null,
    val strength: String ?= null,
    val speed: String ?= null,
    val durability: String ?= null,
    val power: String ?= null,
    val combat: String ?= null,
    val gender: String ?= null,
    val race: String ?= null,
    val height: List<String> ?= null,
    val weight: List<String> ?= null,
    val url: String ?= null
)
