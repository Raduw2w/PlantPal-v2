package com.example.plantpal.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plants")
data class PlantEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val species: String,
    val wateringIntervalDays: Int,
    val nextWateringDate: Long,
    val notes: String?,
    val photoPath: String?
)
