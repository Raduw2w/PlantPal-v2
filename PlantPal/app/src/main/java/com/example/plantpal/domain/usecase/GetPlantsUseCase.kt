package com.example.plantpal.domain.usecase

import com.example.plantpal.domain.repository.PlantRepository

class GetPlantsUseCase(
    private val repository: PlantRepository
) {
    operator fun invoke() = repository.getPlants()
}
