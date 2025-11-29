package com.example.plantpal

import android.app.Application
import androidx.room.Room
import com.example.plantpal.data.local.PlantDatabase
import com.example.plantpal.data.repository.PlantRepositoryImpl

class PlantPalApp : Application() {

    lateinit var database: PlantDatabase
        private set

    lateinit var repository: PlantRepositoryImpl
        private set

    override fun onCreate() {
        super.onCreate()

        database = Room.databaseBuilder(
            applicationContext,
            PlantDatabase::class.java,
            "plant_db"
        ).build()

        repository = PlantRepositoryImpl(database.plantDao())
    }
}
