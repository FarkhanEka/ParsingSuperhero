package com.example.project4_parsingapi_superhero.data.repository

import com.example.project4_parsingapi_superhero.data.remote.HeroApi
import com.example.project4_parsingapi_superhero.domain.model.AboutHero
import com.example.project4_parsingapi_superhero.domain.repository.HeroRepository
import com.example.project4_parsingapi_superhero.utils.Resource
import com.example.project4_parsingapi_superhero.data.mapper.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class HeroRepositoryImpl @Inject constructor(
    private val api: HeroApi
): HeroRepository {
    private val token = "1196c75917e273aa9f9ba96a75a3cb44"
    private val characterId = 498

    override fun getAboutHero(): Flow<Resource<AboutHero>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.getInfoHero(token, characterId)
            val hero = response.toDomain()
            emit(Resource.Success(hero))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Terjadi kesalahan"))
        }
    }
}