package com.example.momo

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.momo.adapter.VehicleListAdapter
import com.example.momo.data.VehicleRepository
import com.example.momo.databinding.ActivityVehicleListBinding
import com.example.momo.model.VehicleCategory

class VehicleListActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CATEGORY = "extra_category"
    }

    private lateinit var binding: ActivityVehicleListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVehicleListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val category = VehicleCategory.fromValue(intent.getStringExtra(EXTRA_CATEGORY))
        val vehicles = VehicleRepository.getVehicles(category)

        binding.tvTitle.text = if (category == null) {
            "Semua kendaraan"
        } else {
            "Pilihan ${category.label}"
        }

        val adapter = VehicleListAdapter(this, vehicles)
        binding.listVehicles.adapter = adapter

        binding.listVehicles.setOnItemClickListener { _, _, position, _ ->
            val item = vehicles[position]
            val intent = Intent(this, VehicleDetailActivity::class.java)
            intent.putExtra(VehicleDetailActivity.EXTRA_VEHICLE_ID, item.id)
            startActivity(intent)
        }
    }
}
