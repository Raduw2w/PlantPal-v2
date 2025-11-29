package com.example.plantpal.domain.usecase

import com.example.plantpal.domain.model.Plant
import com.example.plantpal.domain.repository.PlantRepository

class UpdatePlantUseCase(
    private val repository: PlantRepository
) {
    suspend operator fun invoke(plant: Plant) {
        repository.updatePlant(plant)
    }
}
