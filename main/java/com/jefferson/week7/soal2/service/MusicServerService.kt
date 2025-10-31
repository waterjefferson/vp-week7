package com.jefferson.week7.soal2.service

import com.jefferson.week7.soal2.model.*
import retrofit2.http.GET
import retrofit2.http.Query

interface MusicService {

    @GET("search.php")
    suspend fun searchArtist(@Query("s") name: String): ArtistResponse

    @GET("searchalbum.php")
    suspend fun getAlbums(@Query("s") name: String): AlbumListResponse

    @GET("album.php")
    suspend fun getAlbumDetail(@Query("m") albumId: String): AlbumDetailResponse

    @GET("track.php")
    suspend fun getTracks(@Query("m") albumId: String): TrackResponse
}
