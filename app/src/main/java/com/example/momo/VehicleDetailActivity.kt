package com.example.momo

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.momo.data.VehicleRepository
import com.example.momo.databinding.ActivityVehicleDetailBinding
import java.net.URLEncoder
import java.text.NumberFormat
import java.util.Locale

class VehicleDetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_VEHICLE_ID = "extra_vehicle_id"
    }

    private lateinit var binding: ActivityVehicleDetailBinding
    private val rupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVehicleDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val vehicleId = intent.getIntExtra(EXTRA_VEHICLE_ID, -1)
        val vehicle = VehicleRepository.getVehicleById(vehicleId)
        if (vehicle == null) {
            Toast.makeText(this, "Data kendaraan tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        binding.imgVehicle.setImageResource(vehicle.imageResId)
        binding.tvName.text = vehicle.name
        binding.tvMeta.text = "${vehicle.category.label} • ⭐ ${vehicle.rating}"
        binding.tvPrice.text = "${rupiah.format(vehicle.pricePerDay)} / hari"
        binding.tvDesc.text = vehicle.description

        binding.btnShare.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Sewa ${vehicle.name} di MoMo!\nHarga: ${rupiah.format(vehicle.pricePerDay)} per hari\nRating: ${vehicle.rating}/5"
                )
            }
            startActivity(Intent.createChooser(shareIntent, "Bagikan kendaraan via"))
        }

        binding.btnLocation.setOnClickListener {
            val mapQuery = "MoMo Rental"
            val encodedQuery = URLEncoder.encode(mapQuery, Charsets.UTF_8.name())
            val mapIntent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$encodedQuery")).apply {
                setPackage("com.google.android.apps.maps")
            }
            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.app.goo.gl/cnGEKrLFZkA3wDQu8")))
            }
        }

        binding.btnPhone.setOnClickListener {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:+6289622114854")))
        }

        binding.btnRentNow.setOnClickListener {
            Toast.makeText(this, "Berhasil menyewa ${vehicle.name}!", Toast.LENGTH_SHORT).show()
        }
    }
}
