package com.example.rickmortyapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickmortyapp.data.KarakterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

class KarakterViewModel : ViewModel() {
    private val repository = KarakterRepository()

    private val _uiState = MutableStateFlow<KarakterUiState>(KarakterUiState.Loading)
    val uiState: StateFlow<KarakterUiState> = _uiState.asStateFlow()

    init {
        muat()
    }

    fun muat() {
        _uiState.value = KarakterUiState.Loading
        viewModelScope.launch {
            repository.ambilKarakter()
                .onSuccess { _uiState.value = KarakterUiState.Success(it) }
                .onFailure { _uiState.value = KarakterUiState.Error(pesanDari(it)) }
        }
    }

    private fun pesanDari(e: Throwable): String = when (e) {
        is IOException -> "Tidak ada koneksi internet. Periksa jaringanmu."
        is HttpException -> "Server bermasalah (kode ${e.code()})."
        is SerializationException -> "Data dari server tidak bisa dibaca."
        else -> "Terjadi kesalahan."
    }
}