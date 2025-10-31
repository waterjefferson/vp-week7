package com.jefferson.week7.soal2.dto

data class TrackResponseDto(
    val track: List<TrackItem>?
) {
    data class TrackItem(
        val idTrack: String?,
        val strTrack: String?,
        val intDuration: String?,
        val strMusicVid: String?
    )
}
