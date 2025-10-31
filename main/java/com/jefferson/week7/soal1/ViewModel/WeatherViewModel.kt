package com.jefferson.week7.soal1.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jefferson.week7.soal1.model.Weather
import com.jefferson.week7.soal1.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException

data class WeatherUiState(
    val isLoading: Boolean = false,
    val weather: Weather? = null,
    val errorMessage: String? = null
)

class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun fetchWeather(city: String, apiKey: String) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState(isLoading = true)
            try {
                val model = repository.fetchWeather(city.trim(), apiKey)
                _uiState.value = WeatherUiState(weather = model)
            } catch (e: Exception) {
                val msg = when(e) {
                    is IOException -> "Network error. Check your connection."
                    else -> e.message ?: "Unknown error"
                }
                _uiState.value = WeatherUiState(errorMessage = msg)
            }
        }
    }

    fun clear() {
        _uiState.value = WeatherUiState()
    }
}
