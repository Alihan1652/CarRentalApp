package com.example.carrentalapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CarAdapter(private val carList: List<Car>) :
    RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    class CarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val carName: TextView = itemView.findViewById(R.id.tvCarName)
        val carPrice: TextView = itemView.findViewById(R.id.tvCarPrice)
        val carImage: ImageView = itemView.findViewById(R.id.ivCarImage)
        val carType: TextView = itemView.findViewById(R.id.tvCarType)
        val carTransmission: TextView = itemView.findViewById(R.id.tvCarTransmission)
        val carAC: TextView = itemView.findViewById(R.id.tvCarAC)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_car, parent, false)
        return CarViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val currentCar = carList[position]
        holder.carName.text = currentCar.name
        holder.carPrice.text = currentCar.pricePerDay
        holder.carImage.setImageResource(currentCar.imageResId)
        holder.carType.text = currentCar.type
        holder.carTransmission.text = currentCar.transmission
        holder.carAC.text = "AC: ${currentCar.ac}"
    }

    override fun getItemCount() = carList.size
}