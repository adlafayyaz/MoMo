package com.example.momo.model

enum class VehicleCategory(val label: String) {
    SUV("SUV"),
    SEDAN("Sedan"),
    MPV("MPV"),
    MOTOR("Motor");

    companion object {
        fun fromValue(value: String?): VehicleCategory? {
            return entries.firstOrNull { category ->
                category.name.equals(value, ignoreCase = true) ||
                    category.label.equals(value, ignoreCase = true)
            }
        }
    }
}
