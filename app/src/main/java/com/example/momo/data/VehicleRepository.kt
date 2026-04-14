package com.example.momo.data

import com.example.momo.R
import com.example.momo.model.Vehicle
import com.example.momo.model.VehicleCategory

object VehicleRepository {

    private val vehicles = listOf(
        Vehicle(
            id = 1,
            name = "Toyota Fortuner",
            category = VehicleCategory.SUV,
            pricePerDay = 650000,
            rating = 4.9,
            description = "SUV premium dengan kabin lega, ground clearance tinggi, dan kenyamanan yang cocok untuk perjalanan keluarga maupun kebutuhan bisnis.",
            imageResId = R.drawable.kendaraan_1
        ),
        Vehicle(
            id = 2,
            name = "Honda Civic",
            category = VehicleCategory.SEDAN,
            pricePerDay = 500000,
            rating = 4.8,
            description = "Sedan modern dengan performa responsif, interior nyaman, dan tampilan elegan untuk perjalanan dalam kota atau acara formal.",
            imageResId = R.drawable.kendaraan_2
        ),
        Vehicle(
            id = 3,
            name = "Toyota Avanza",
            category = VehicleCategory.MPV,
            pricePerDay = 350000,
            rating = 4.7,
            description = "MPV keluarga yang efisien, muat banyak penumpang, dan cocok dipakai untuk kebutuhan harian, perjalanan kerja, atau liburan singkat.",
            imageResId = R.drawable.kendaraan_3
        ),
        Vehicle(
            id = 4,
            name = "Yamaha NMAX",
            category = VehicleCategory.MOTOR,
            pricePerDay = 150000,
            rating = 4.6,
            description = "Motor skutik premium yang lincah, hemat bahan bakar, dan nyaman dipakai untuk mobilitas cepat di area perkotaan.",
            imageResId = R.drawable.kendaraan_4
        )
    )

    fun getVehicles(category: VehicleCategory? = null): List<Vehicle> {
        return if (category == null) {
            vehicles
        } else {
            vehicles.filter { it.category == category }
        }
    }

    fun getVehicleById(id: Int): Vehicle? = vehicles.firstOrNull { it.id == id }
}
