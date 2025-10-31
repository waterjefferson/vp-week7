package com.jefferson.week7.soal1.dto

data class WeatherResponseDto(
    val name: String,
    val weather: List<WeatherDto>,
    val main: MainDto,
    val wind: WindDto,
    val sys: SysDto
)

data class WeatherDto(val main: String, val description: String)
data class MainDto(val temp: Double, val humidity: Int, val feels_like: Double, val pressure: Int)
data class WindDto(val speed: Double)
data class SysDto(val sunrise: Long, val sunset: Long)
