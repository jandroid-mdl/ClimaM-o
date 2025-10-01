package com.example.climamio.data.repository

import com.example.climamio.data.remote.RetrofitInstance
import com.example.climamio.data.remote.toWeatherInfo
import com.example.climamio.domain.model.WeatherInfo

class WeatherRepository {

    suspend fun getCurrentWeather(city: String, apiKey: String): WeatherInfo {
        val dto = RetrofitInstance.api.getCurrentWeather(city, apiKey)
        return dto.toWeatherInfo()
    }
}
