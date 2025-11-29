package com.example.plantpal.domain.usecase

import com.example.plantpal.domain.repository.PlantRepository

class DeletePlantUseCase(
    private val repository: PlantRepository
) {
    suspend operator fun invoke(id: Long) {
        repository.deletePlant(id)
    }
}
