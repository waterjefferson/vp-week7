package com.jefferson.week7.soal2.dto

data class AlbumResponseDto(
    val album: List<AlbumItem>?
) {
    data class AlbumItem(
        val idAlbum: String?,
        val strAlbum: String?,
        val intYearReleased: String?,
        val strAlbumThumb: String?
    )
}
