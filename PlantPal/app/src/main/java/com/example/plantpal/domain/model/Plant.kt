package com.example.plantpal.domain.model

data class Plant(
    val id: Long,
    val name: String,
    val species: String,
    val wateringIntervalDays: Int,
    val nextWateringDate: Long,
    val notes: String? = null,
    val photoPath: String? = null
)
