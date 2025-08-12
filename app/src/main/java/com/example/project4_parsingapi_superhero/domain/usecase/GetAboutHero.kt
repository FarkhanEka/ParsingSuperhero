package com.example.project4_parsingapi_superhero.domain.usecase

import com.example.project4_parsingapi_superhero.domain.model.AboutHero
import com.example.project4_parsingapi_superhero.domain.repository.HeroRepository
import com.example.project4_parsingapi_superhero.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAboutHero @Inject constructor(
    private val repository: HeroRepository
) {
    operator fun invoke():Flow<Resource<AboutHero>>{
        return repository.getAboutHero()
    }
}