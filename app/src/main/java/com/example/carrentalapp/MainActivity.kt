package com.example.carrentalapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewCars)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val carList = listOf(
            Car("BMW 5 Series", "€76/day", R.drawable.bmw, "Luxury", "Automatic", "Yes"),
            Car("Audi A6", "€70/day", R.drawable.audi, "Luxury", "Automatic", "Yes"),
            Car("Mercedes C Class", "€68/day", R.drawable.mercedes, "Business", "Automatic", "Yes"),
            Car("Toyota Corolla", "€40/day", R.drawable.toyota, "Economy", "Manual", "Yes"),
            Car("Ford Focus", "€35/day", R.drawable.ford, "Economy", "Manual", "No")
        )

        recyclerView.adapter = CarAdapter(carList)
    }
}