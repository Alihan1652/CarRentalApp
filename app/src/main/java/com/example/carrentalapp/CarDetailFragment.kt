package com.example.carrentalapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import coil.load
import com.example.carrentalapp.databinding.FragmentCarDetailBinding

class CarDetailFragment : Fragment() {

    private lateinit var binding: FragmentCarDetailBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCarDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = CarDetailFragmentArgs.fromBundle(requireArguments())
        binding.tvDetailCarName.text = args.carName
        binding.tvDetailCarPrice.text = args.carPrice
        binding.ivDetailCar.load(args.carImageUrl)

    }
}
