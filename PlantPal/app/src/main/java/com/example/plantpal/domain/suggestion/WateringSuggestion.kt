package com.example.plantpal.domain.suggestion

data class WateringSuggestion(
    val species: String,
    val notes: String,
    val intervalDays: Int
)
