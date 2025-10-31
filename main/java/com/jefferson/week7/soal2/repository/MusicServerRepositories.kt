package com.jefferson.week7.soal2.repository

import com.jefferson.week7.soal2.container.RetrofitInstance
import com.jefferson.week7.soal2.dto.ArtistResponseDto
import com.jefferson.week7.soal2.dto.AlbumResponseDto
import com.jefferson.week7.soal2.dto.TrackResponseDto
import com.jefferson.week7.soal2.model.Artist
import com.jefferson.week7.soal2.model.Album
import com.jefferson.week7.soal2.model.Track
import com.jefferson.week7.soal2.service.ApiService

class ArtistRepository(
    private val service: ApiService = RetrofitInstance.api
) {

    suspend fun searchArtist(name: String): List<Artist> {
        val dto: ArtistResponseDto = service.searchArtist(name)
        return dto.artists?.map { it.toModel() } ?: emptyList()
    }

    suspend fun getAlbums(artistName: String): List<Album> {
        val dto: AlbumResponseDto = service.getAlbums(artistName)
        return dto.album?.map { it.toModel() } ?: emptyList()
    }

    suspend fun getAlbumDetail(id: String): Album? {
        val dto: AlbumResponseDto = service.getAlbumDetail(id)
        return dto.album?.firstOrNull()?.toModel()
    }

    suspend fun getTracks(albumId: String): List<Track> {
        val dto: TrackResponseDto = service.getTracks(albumId)
        return dto.track?.map { it.toModel() } ?: emptyList()
    }

    // ========== DTO -> Model Converters ==========

    private fun ArtistResponseDto.ArtistItem.toModel(): Artist {
        return Artist(
            id = idArtist ?: "",
            name = strArtist ?: "",
            genre = strGenre ?: "",
            bio = strBiographyEN ?: "",
            thumb = strArtistThumb ?: "",
            banner = strArtistBanner ?: ""
        )
    }

    private fun AlbumResponseDto.AlbumItem.toModel(): Album {
        return Album(
            id = idAlbum ?: "",
            title = strAlbum ?: "",
            year = intYearReleased ?: "",
            thumb = strAlbumThumb ?: ""
        )
    }

    private fun TrackResponseDto.TrackItem.toModel(): Track {
        return Track(
            id = idTrack ?: "",
            name = strTrack ?: "",
            duration = intDuration ?: "",
            preview = strMusicVid ?: ""
        )
    }
}
