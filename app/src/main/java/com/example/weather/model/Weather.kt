package com.example.weatherapp.model

data class Weather(
    val city: String,
    val temperature: Int,
    val condition: String,
    val sunrise: String,
    val windSpeed: String,
    val humidity: Int,
    val pressure: Int
)
