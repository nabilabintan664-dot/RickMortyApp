package com.example.rickmortyapp.ui

import com.example.rickmortyapp.data.Karakter

sealed interface KarakterUiState {
    data object Loading : KarakterUiState
    data class Success(val daftar: List<Karakter>) : KarakterUiState
    data class Error(val pesan: String) : KarakterUiState
}