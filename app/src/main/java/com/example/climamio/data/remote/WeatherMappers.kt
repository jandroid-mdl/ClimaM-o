package com.example.climamio.data.remote

import com.example.climamio.domain.model.WeatherInfo

fun WeatherDto.toWeatherInfo(): WeatherInfo {
    val weatherDetails = weather.firstOrNull() ?: WeatherInfoDto("", "")
    return WeatherInfo(
        city = city,
        temperature = main.temperature,
        description = weatherDetails.description,
        iconUrl = "https://openweathermap.org/img/wn/${weatherDetails.icon}@2x.png"
    )
}
