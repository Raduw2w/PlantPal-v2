package com.example.plantpal.data.repository

import com.example.plantpal.data.local.PlantDao
import com.example.plantpal.data.local.PlantEntity
import com.example.plantpal.domain.model.Plant
import com.example.plantpal.domain.repository.PlantRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlantRepositoryImpl(
    private val dao: PlantDao
) : PlantRepository {

    override fun getPlants(): Flow<List<Plant>> =
        dao.getPlants().map { list ->
            list.map { it.toDomain() }
        }

    override suspend fun addPlant(plant: Plant) {
        dao.insert(plant.toEntity())
    }

    override suspend fun updatePlant(plant: Plant) {
        dao.update(plant.toEntity())
    }

    override suspend fun deletePlant(id: Long) {
        dao.deleteById(id)
    }

    // Mappers

    private fun PlantEntity.toDomain() = Plant(
        id = id,
        name = name,
        species = species,
        wateringIntervalDays = wateringIntervalDays,
        nextWateringDate = nextWateringDate,
        notes = notes,
        photoPath = photoPath
    )

    private fun Plant.toEntity() = PlantEntity(
        id = id,
        name = name,
        species = species,
        wateringIntervalDays = wateringIntervalDays,
        nextWateringDate = nextWateringDate,
        notes = notes,
        photoPath = photoPath
    )
}
