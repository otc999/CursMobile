package com.example.cursmobile.di

import com.example.cursmobile.data.remote.api.CityApiService
import com.example.cursmobile.data.remote.api.WeatherApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {

    private val cityRetrofit = Retrofit.Builder()
        .baseUrl("https://api.api-ninjas.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val weatherRetrofit = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val cityApi: CityApiService =
        cityRetrofit.create(CityApiService::class.java)

    val weatherApi: WeatherApiService =
        weatherRetrofit.create(WeatherApiService::class.java)
}