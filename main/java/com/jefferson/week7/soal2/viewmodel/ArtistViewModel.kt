package com.jefferson.week7.soal2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jefferson.week7.soal2.model.Artist
import com.jefferson.week7.soal2.model.Album
import com.jefferson.week7.soal2.repository.ArtistRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ArtistViewModel(
    private val repo: ArtistRepository = ArtistRepository()
) : ViewModel() {

    private val _state = MutableStateFlow(ArtistState())
    val state: StateFlow<ArtistState> = _state

    fun loadArtist(name: String) {
        viewModelScope.launch {
            _state.value = ArtistState(isLoading = true)

            try {
                val artists = repo.searchArtist(name)
                val artist = artists.firstOrNull()

                val albums = repo.getAlbums(name)

                _state.value = ArtistState(
                    artist = artist,
                    albums = albums,
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = ArtistState(
                    error = e.message ?: "Unknown error",
                    isLoading = false
                )
            }
        }
    }
}

data class ArtistState(
    val artist: Artist? = null,
    val albums: List<Album>? = null,
    val isLoading: Boolean = false,
    val error: String = ""
)
