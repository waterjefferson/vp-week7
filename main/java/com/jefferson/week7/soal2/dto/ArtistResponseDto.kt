package com.jefferson.week7.soal2.dto

data class ArtistResponseDto(
    val artists: List<ArtistItem>?
) {
    data class ArtistItem(
        val idArtist: String?,
        val strArtist: String?,
        val strGenre: String?,
        val strBiographyEN: String?,
        val strArtistThumb: String?,
        val strArtistBanner: String?
    )
}
