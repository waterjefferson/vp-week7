package com.jefferson.week7.soal2.model

data class Track(val track: List<TrackResponse>?)
data class TrackResponse(
    val id: String,
    val title: String,
    val duration: String
)
