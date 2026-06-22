package com.example.cursmobile.data.remote

import com.example.cursmobile.data.remote.api.CityApiService
import com.example.cursmobile.data.remote.api.WeatherApiService
import com.example.cursmobile.domain.model.Weather
import com.example.cursmobile.domain.repository.WeatherRepository
import kotlin.collections.first

class WeatherRepositoryImpl(
    private val cityApi: CityApiService,
    private val weatherApi: WeatherApiService
) : WeatherRepository {

    private val apiKey = "shHcZ6VSoUDhn7q9M25fNrt1fsIO45nistDwAuc5"

    override suspend fun getWeatherByCity(cityName: String): Weather {
        val city = cityApi.getCityByName(cityName, apiKey).first()

        val weatherDto = weatherApi.getWeather(
            lat = city.latitude,
            lon = city.longitude
        )

        return Weather(
            city = city.name,
            temperatures = weatherDto.hourly.temperature_2m,
            times = weatherDto.hourly.time
        )
    }
}