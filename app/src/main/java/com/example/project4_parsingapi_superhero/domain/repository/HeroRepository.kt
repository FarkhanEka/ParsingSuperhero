package com.example.project4_parsingapi_superhero.domain.repository

import com.example.project4_parsingapi_superhero.domain.model.AboutHero
import com.example.project4_parsingapi_superhero.utils.Resource
import kotlinx.coroutines.flow.Flow

interface HeroRepository {
    fun getAboutHero(): Flow<Resource<AboutHero>>
}