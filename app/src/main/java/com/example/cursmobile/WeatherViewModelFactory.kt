package com.example.cursmobile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cursmobile.data.remote.WeatherRepositoryImpl
import com.example.cursmobile.di.NetworkModule
import com.example.cursmobile.domain.usecase.GetWeatherByCityUseCase
import com.example.cursmobile.ui.screen.WeatherViewModel

class WeatherViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        val repository = WeatherRepositoryImpl(
            cityApi = NetworkModule.cityApi,
            weatherApi = NetworkModule.weatherApi
        )

        val useCase = GetWeatherByCityUseCase(repository)

        return WeatherViewModel(useCase) as T
    }
}