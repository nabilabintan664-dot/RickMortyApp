package com.example.rickmortyapp.data

import retrofit2.http.GET
import retrofit2.http.Query

interface RickMortyApi {
    @GET("character")
    suspend fun ambilKarakter(@Query("page") halaman: Int = 1): KarakterResponse
}