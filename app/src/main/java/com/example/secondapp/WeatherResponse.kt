package com.example.secondapp

data class WeatherResponse(
    val name: String,
    val main: MainData,
    val weather: List<Weather>
)
