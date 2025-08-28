package com.example.climamio.presentation

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import com.example.climamio.domain.model.WeatherInfo

class WeatherViewModel : ViewModel() {

    private val _weatherInfo = mutableStateOf(
        WeatherInfo(
            city = "Santiago",
            temperature = 23.5,
            description = "Cielo despejado",
            iconUrl = "https://openweathermap.org/img/wn/01d.png"
        )
    )
    val weatherInfo: State<WeatherInfo> = _weatherInfo
}
