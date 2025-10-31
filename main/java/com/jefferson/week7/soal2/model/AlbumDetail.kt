package com.jefferson.week7.soal2.model

data class AlbumDetail(val album: List<AlbumDetailResponse>?)
data class AlbumDetailResponse(
    val idAlbum: String?,
    val strAlbum: String?,
    val strAlbumThumb: String?,
    val intYearReleased: String?,
    val strGenre: String?,
    val strDescriptionEN: String?
)