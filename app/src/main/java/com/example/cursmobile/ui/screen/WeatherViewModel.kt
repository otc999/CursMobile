package com.example.cursmobile.ui.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cursmobile.domain.model.Weather
import com.example.cursmobile.domain.usecase.GetWeatherByCityUseCase
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val getWeatherByCity: GetWeatherByCityUseCase
) : ViewModel() {

    var uiState by mutableStateOf<WeatherUiState>(WeatherUiState.Idle)
        private set

    fun loadWeather(city: String) {
        viewModelScope.launch {
            uiState = WeatherUiState.Loading
            try {
                val weather = getWeatherByCity(city)
                uiState = WeatherUiState.Success(weather)
            } catch (e: Exception) {
                uiState = WeatherUiState.Error(e.message ?: "Error")
            }
        }
    }
}

sealed class WeatherUiState {
    object Idle : WeatherUiState()
    object Loading : WeatherUiState()
    data class Success(val weather: Weather) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}