package com.jefferson.week7.soal1.repository

import com.jefferson.week7.soal1.dto.WeatherResponseDto
import com.jefferson.week7.soal1.model.Weather
import com.jefferson.week7.soal1.container.WeatherContainer

class WeatherRepository(
    private val service: com.jefferson.week7.soal1.service.WeatherService = WeatherContainer.weatherService
) {

    // Throws IOException or other exceptions to be handled by caller (ViewModel)
    suspend fun fetchWeather(city: String, apiKey: String): Weather {
        val dto: WeatherResponseDto = service.getCurrentWeather(city, apiKey)
        return dto.toModel()
    }

    // conversion DTO -> Model
    private fun WeatherResponseDto.toModel(): Weather {
        val w = this.weather.firstOrNull()
        return Weather(
            cityName = this.name,
            mainCondition = w?.main ?: "",
            description = w?.description ?: "",
            tempCelsius = this.main.temp,
            humidity = this.main.humidity,
            feelsLike = this.main.feels_like,
            pressure = this.main.pressure,
            windSpeed = this.wind.speed,
            sunrise = this.sys.sunrise,
            sunset = this.sys.sunset
        )
    }
}
