package bsdex.management.navigator.data.model

import java.time.LocalTime

data class ServiceModel(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val price: Double,
    val durationMinutes: Int,
    val features: List<String>,
    val availableTime: List<LocalTime>? = null,
    val imageUrl: String,
)
