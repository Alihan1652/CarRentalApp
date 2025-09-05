package com.example.carrentalapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.carrentalapp.databinding.FragmentCarListBinding

class CarListFragment : Fragment() {

    private var _binding: FragmentCarListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCarListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val carList = listOf(
            CarModel("BMW 5 Series", "€76/day", "https://www.nicepng.com/png/detail/340-3406804_blue-bmw-m2-coupe-car-png-image-pngpix.png", "Luxury", "Automatic", "Yes"),
            CarModel("Audi A6", "€70/day", "https://www.vhv.rs/dpng/d/490-4906495_white-audi-png-image-audi-car-png-transparent.png", "Luxury", "Automatic", "Yes"),
            CarModel("Mercedes C Class", "€68/day", "https://purepng.com/public/uploads/large/purepng.com-mercedes-amg-gt-solarbeam-carcarvehicletransportmercedes-benzmercedes-amg-961524658442xqrqv.png", "Business", "Automatic", "Yes"),
            CarModel("Toyota Corolla", "€40/day", "https://www.nicepng.com/png/detail/45-459561_best-free-toyota-png-in-high-resolution-toyota.png", "Economy", "Manual", "Yes"),
            CarModel("Ford Focus", "€35/day", "https://www.pngarts.com/files/4/Ford-PNG-Image.png", "Economy", "Manual", "No")
        )

        binding.recyclerViewCars.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewCars.adapter = CarAdapter(carList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


