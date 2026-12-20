package com.example.rickmortyapp.data

import kotlinx.coroutines.CancellationException

class KarakterRepository(
    private val api: RickMortyApi = RetrofitClient.api
) {
    suspend fun ambilKarakter(): Result<List<Karakter>> {
        return try {
            Result.success(api.ambilKarakter().results)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}