package com.example.climamio.data.remote

import com.example.climamio.domain.model.WeatherInfo
import com.google.gson.annotations.SerializedName

data class WeatherDto(
    @SerializedName("name") val city: String,
    @SerializedName("main") val main: MainDto,
    @SerializedName("weather") val weather: List<WeatherInfoDto>
)

data class MainDto(
    @SerializedName("temp") val temperature: Double
)

data class WeatherInfoDto(
    @SerializedName("description") val description: String,
    @SerializedName("icon") val icon: String
)

