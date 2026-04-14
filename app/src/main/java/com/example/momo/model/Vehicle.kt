package com.example.momo.model

data class Vehicle(
    val id: Int,
    val name: String,
    val category: VehicleCategory,
    val pricePerDay: Int,
    val rating: Double,
    val description: String,
    val imageResId: Int
)
