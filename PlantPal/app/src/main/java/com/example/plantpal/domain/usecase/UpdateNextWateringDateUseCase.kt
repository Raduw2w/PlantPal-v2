package com.example.plantpal.domain.usecase

import com.example.plantpal.domain.model.Plant
import com.example.plantpal.domain.repository.PlantRepository

class UpdateNextWateringDateUseCase(
    private val repository: PlantRepository
) {
    suspend operator fun invoke(plant: Plant, now: Long) {
        val updated = plant.copy(
            nextWateringDate = now + plant.wateringIntervalDays * 24L * 60L * 60L * 1000L
        )
        repository.updatePlant(updated)
    }
}
