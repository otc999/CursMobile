package com.example.cursmobile.domain.repository

import com.example.cursmobile.domain.model.Weather

interface WeatherRepository {
    suspend fun getWeatherByCity(cityName: String): Weather
}