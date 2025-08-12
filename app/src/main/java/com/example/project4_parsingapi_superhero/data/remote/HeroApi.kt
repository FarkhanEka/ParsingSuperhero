package com.example.project4_parsingapi_superhero.data.remote

import com.example.project4_parsingapi_superhero.data.model.HeroResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

interface HeroApi {
    @GET("{access-token}/{character-id}")
    suspend fun getInfoHero(
        @Path("access-token") accessToken: String,
        @Path("character-id")  charcterId: Int
    ): HeroResponseDto
}