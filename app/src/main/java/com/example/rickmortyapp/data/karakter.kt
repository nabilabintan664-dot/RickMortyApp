package com.example.rickmortyapp.data

import kotlinx.serialization.Serializable

@Serializable
data class KarakterResponse(
    val results: List<Karakter>
)

@Serializable
data class Karakter(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val image: String
)