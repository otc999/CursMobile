package com.example.cursmobile.data.remote.dto

data class WeatherDto(
    val hourly: HourlyDto
)

data class HourlyDto(
    val time: List<String>,
    val temperature_2m: List<Double>
)
