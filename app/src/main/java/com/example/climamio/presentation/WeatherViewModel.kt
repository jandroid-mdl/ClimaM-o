package com.example.climamio.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.climamio.data.repository.WeatherRepository
import com.example.climamio.domain.model.WeatherInfo
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _weatherInfo = mutableStateOf<WeatherInfo?>(null)
    val weatherInfo: State<WeatherInfo?> = _weatherInfo

    private val apiKey = "73ee4c61af4f4c1e56fdc844004af033" // <-- Reemplaza esto con tu clave real

    init {
        fetchWeather("Temuco")
    }

    private fun fetchWeather(city: String) {
        viewModelScope.launch {
            try {
                println("Llamando a la API con ciudad: $city y key: $apiKey")
                val info = repository.getCurrentWeather(city, apiKey)
                println("Clima recibido: $info")
                _weatherInfo.value = info
            } catch (e: Exception) {
                e.printStackTrace()
                println("Error al obtener el clima: ${e.localizedMessage}")
            }
        }
    }

}
