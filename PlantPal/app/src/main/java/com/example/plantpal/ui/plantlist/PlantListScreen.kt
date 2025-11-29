package com.example.plantpal.ui.plantlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.plantpal.domain.model.Plant
import androidx.compose.runtime.collectAsState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PlantListScreen(
    vm: PlantListViewModel,
    onPhotoClick: (Plant) -> Unit,
    onSetWateringDate: (Plant) -> Unit
) {
    val plants by vm.plants.collectAsState()

    var name by remember { mutableStateOf("") }
    var species by remember { mutableStateOf("") }
    var days by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("PlantPal 🌿", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Plant name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = species,
            onValueChange = { species = it },
            label = { Text("Species") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = days,
            onValueChange = { days = it },
            label = { Text("Watering interval (days)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                val d = days.toIntOrNull()
                if (!name.isBlank() && !species.isBlank() && d != null && d > 0) {
                    vm.addPlant(name, species, d)
                    name = ""
                    species = ""
                    days = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add plant")
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(plants) { plant ->
                PlantItem(
                    plant = plant,
                    onDelete = { vm.deletePlant(plant) },
                    onPhoto = { onPhotoClick(plant) },
                    onSetWateringDate = { onSetWateringDate(plant) },
                    onWaterNow = { vm.waterNow(plant) }
                )
            }
        }
    }
}

@Composable
fun PlantItem(
    plant: Plant,
    onDelete: () -> Unit,
    onPhoto: () -> Unit,
    onSetWateringDate: () -> Unit,
    onWaterNow: () -> Unit
) {
    val dateFormat = remember {
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth()
        ) {

            if (plant.photoPath != null) {
                Image(
                    painter = rememberAsyncImagePainter(model = plant.photoPath),
                    contentDescription = "Plant photo",
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.width(12.dp))
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(plant.name, fontWeight = FontWeight.Bold)
                Text("Species: ${plant.species}")
                Text("Water every ${plant.wateringIntervalDays} days")

                if (plant.nextWateringDate > 0L) {
                    Text("Next watering: ${dateFormat.format(Date(plant.nextWateringDate))}")
                }
            }

            Column(
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(
                    text = "Delete",
                    modifier = Modifier
                        .clickable { onDelete() }
                        .padding(4.dp)
                )
                Text(
                    text = "Take photo",
                    modifier = Modifier
                        .clickable { onPhoto() }
                        .padding(4.dp)
                )
                Text(
                    text = "Set watering date",
                    modifier = Modifier
                        .clickable { onSetWateringDate() }
                        .padding(4.dp)
                )
                Text(
                    text = "Water now",
                    modifier = Modifier
                        .clickable { onWaterNow() }
                        .padding(4.dp)
                )
            }
        }
    }
}
