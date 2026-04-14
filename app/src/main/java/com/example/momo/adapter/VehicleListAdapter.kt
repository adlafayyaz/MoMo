package com.example.momo.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.momo.databinding.ItemVehicleRowBinding
import com.example.momo.model.Vehicle
import java.text.NumberFormat
import java.util.Locale

class VehicleListAdapter(
    context: Context,
    private val items: List<Vehicle>
) : ArrayAdapter<Vehicle>(context, 0, items) {

    private val rupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding: ItemVehicleRowBinding
        val view: View

        if (convertView == null) {
            binding = ItemVehicleRowBinding.inflate(LayoutInflater.from(context), parent, false)
            view = binding.root
            view.tag = binding
        } else {
            view = convertView
            binding = view.tag as ItemVehicleRowBinding
        }

        val item = items[position]
        binding.imgVehicle.setImageResource(item.imageResId)
        binding.tvName.text = item.name
        binding.tvCategory.text = item.category.label
        binding.tvPrice.text = rupiah.format(item.pricePerDay)
        binding.tvRating.text = "⭐ ${item.rating}"

        return view
    }
}
