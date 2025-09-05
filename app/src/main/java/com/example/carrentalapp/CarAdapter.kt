package com.example.carrentalapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.carrentalapp.databinding.ItemCarBinding

class CarAdapter(private val carList: List<CarModel>) :
    RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    inner class CarViewHolder(val binding: ItemCarBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val binding = ItemCarBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CarViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = carList[position]
        with(holder.binding) {
            tvCarName.text = car.name
            tvCarPrice.text = car.pricePerDay
            tvCarType.text = car.type
            tvCarTransmission.text = car.transmission
            tvCarAC.text = "AC: ${car.ac}"

            ivCarImage.load(car.imageUrl) {
                crossfade(true)
            }
        }
    }

    override fun getItemCount(): Int = carList.size
}

