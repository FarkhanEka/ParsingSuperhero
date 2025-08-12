package com.example.project4_parsingapi_superhero.presentation.di

import com.example.project4_parsingapi_superhero.data.remote.HeroApi
import com.example.project4_parsingapi_superhero.data.repository.HeroRepositoryImpl
import com.example.project4_parsingapi_superhero.domain.repository.HeroRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    fun provideSuperheroApi(): HeroApi {
        return Retrofit.Builder()
            .baseUrl("https://superheroapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(HeroApi::class.java)
    }

    @Provides
    fun provideRepository(api: HeroApi): HeroRepository {
        return HeroRepositoryImpl(api)
    }
}