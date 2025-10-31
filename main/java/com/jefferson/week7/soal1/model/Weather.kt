package com.jefferson.week7.soal1.model

data class Weather(
    val cityName: String,
    val mainCondition: String,
    val description: String,
    val tempCelsius: Double,
    val humidity: Int,
    val feelsLike: Double,
    val pressure: Int,
    val windSpeed: Double,
    val sunrise: Long,
    val sunset: Long
)