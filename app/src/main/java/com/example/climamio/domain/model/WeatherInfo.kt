package com.example.climamio.domain.model

data class WeatherInfo (
    val city: String,
    val temperature: Double,
    val description: String,
    val iconUrl: String
)