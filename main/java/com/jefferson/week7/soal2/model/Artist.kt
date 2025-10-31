package com.jefferson.week7.soal2.model

data class Artist(val artists: List<ArtistResponse>?)
data class ArtistResponse(
    val id: String,
    val name: String,
    val genre: String,
    val biography: String,
    val thumb: String,
    val banner: String
)

