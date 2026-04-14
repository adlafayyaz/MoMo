package com.example.momo

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.momo.databinding.ActivityMainBinding
import com.example.momo.model.VehicleCategory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
    }

    private fun setupUI() {
        binding.tvGreeting.text = "Selamat datang,"

        binding.btnExplore.setOnClickListener { openVehicleList() }
        binding.categorySUV.setOnClickListener { openVehicleList(VehicleCategory.SUV) }
        binding.categorySEDAN.setOnClickListener { openVehicleList(VehicleCategory.SEDAN) }
        binding.categoryMPV.setOnClickListener { openVehicleList(VehicleCategory.MPV) }
        binding.categoryMOTOR.setOnClickListener { openVehicleList(VehicleCategory.MOTOR) }
    }

    private fun openVehicleList(category: VehicleCategory? = null) {
        val intent = Intent(this, VehicleListActivity::class.java)
        if (category != null) {
            intent.putExtra(VehicleListActivity.EXTRA_CATEGORY, category.name)
        }
        startActivity(intent)
    }
}
