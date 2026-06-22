package com.example.cursmobile.data.remote.api

import com.example.cursmobile.data.remote.dto.CityDto
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface CityApiService {

    @GET("v1/city")
    suspend fun getCityByName(
        @Query("name") cityName:String,
        @Header("X-Api-Key") apiKey: String
    ): List<CityDto>
}