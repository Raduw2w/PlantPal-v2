package com.example.plantpal.ui.plantlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.plantpal.data.local.PlantDatabase
import com.example.plantpal.data.repository.PlantRepositoryImpl
import com.example.plantpal.domain.model.Plant
import com.example.plantpal.domain.usecase.*
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


    private val db = PlantDatabase.get(app)
    private val repo = PlantRepositoryImpl(db.plantDao())

    private val useCases = PlantUseCases(
        addPlant = AddPlantUseCase(repo),
        deletePlant = DeletePlantUseCase(repo),
        getPlants = GetPlantsUseCase(repo),
        updatePlantPhoto = UpdatePlantPhotoUseCase(repo),
        updateNextWateringDate = UpdateNextWateringDateUseCase(repo)
    )

    val plants: StateFlow<List<Plant>> = useCases.getPlants().stateIn(
        scope = viewModelScope,
    val plants: StateFlow<List<Plant>> = useCases.getPlants().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
        }
    }

            useCases.addPlant(name, species, days)
}



