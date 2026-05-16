package com.example.suryasaktii1.data

data class EnergyLog(
    val generation: Double = 0.0,
    val consumption: Double = 0.0,
    val battery: Double = 0.0,
    val weather: String = ""
)