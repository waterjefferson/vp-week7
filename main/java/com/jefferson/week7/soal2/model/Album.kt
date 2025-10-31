package com.jefferson.week7.soal2.model

data class AlbumListResponse(
    val album: List<Album>?
)

data class Album(
    val id: String,
    val title: String,
    val year: String,
    val thumb: String
)


