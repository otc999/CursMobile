package com.example.cursmobile.domain.model

data class Weather(
    val city: String,
    val temperatures: List<Double>,
    val times: List<String>
)