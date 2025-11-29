package com.example.plantpal.domain.suggestion

object WateringSuggestionService {

    private val suggestions = listOf(
        // 🌵 Cacti
        WateringSuggestion(
            species = "Mammillaria",
            intervalDays = 10,
            notes = "Water every 10–14 days in summer. Let soil dry completely. Very little in winter."
        ),
        WateringSuggestion(
            species = "Echinocactus grusonii",
            intervalDays = 14,
            notes = "Water every 2–3 weeks. Very drought tolerant. Almost no water in winter."
        ),
        WateringSuggestion(
            species = "Opuntia",
            intervalDays = 14,
            notes = "Water every 10–20 days. Ensure good drainage."
        ),
        WateringSuggestion(
            species = "Astrophytum",
            intervalDays = 14,
            notes = "Water every 2–3 weeks. Sensitive to overwatering."
        ),
        WateringSuggestion(
            species = "Gymnocalycium",
            intervalDays = 10,
            notes = "Water every 10–14 days. Tolerates semi-shade."
        ),

        // 🌺 Orchids
        WateringSuggestion(
            species = "Phalaenopsis",
            intervalDays = 7,
            notes = "Water every 7 days in summer, 10–14 in winter. Soak roots 10–15 min, then drain."
        ),
        WateringSuggestion(
            species = "Dendrobium",
            intervalDays = 7,
            notes = "Water every 5–7 days in summer, every 10 in winter. Do not leave water in tray."
        ),
        WateringSuggestion(
            species = "Cattleya",
            intervalDays = 8,
            notes = "Water every 7–10 days. Let medium dry slightly between waterings."
        ),
        WateringSuggestion(
            species = "Vanda",
            intervalDays = 7,
            notes = "Mist daily and deep soak once a week."
        ),
        WateringSuggestion(
            species = "Oncidium",
            intervalDays = 6,
            notes = "Water every 5–7 days. Keep slightly moist, not soggy."
        )
    )

    fun getForSpecies(species: String): WateringSuggestion? {
        val lower = species.trim().lowercase()
        return suggestions.firstOrNull { it.species.lowercase() == lower }
    }
}
