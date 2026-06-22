package com.example.cursmobile.domain.usecase

import com.example.cursmobile.domain.model.Weather
import com.example.cursmobile.domain.repository.WeatherRepository

class GetWeatherByCityUseCase(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(city: String): Weather {
        return repository.getWeatherByCity(city)
    }
}