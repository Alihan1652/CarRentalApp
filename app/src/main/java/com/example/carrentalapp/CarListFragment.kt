package com.example.carrentalapp
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.carrentalapp.databinding.FragmentCarListBinding

class CarListFragment : Fragment() {

    private lateinit var binding: FragmentCarListBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCarListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val carList = listOf(
            CarModel("BMW 5 Series", "€76/day", "https://images.prismic.io/shacarlacca/ZDhkNDdkZGUtNjlkNy00N2VkLWE3ZDEtZmY0MjU1ZTA0ODdh_53645352-d432-4458-ba7f-908bbac6ffcarulecf-450.png?auto=format,compress", "Luxury", "Automatic Transmission", "Yes"),
            CarModel("Audi A6", "€70/day", "https://audi.safamotor.com/wp-content/uploads/2018/12/audi-a7-sportback-750x422.jpg", "Luxury", "Automatic Transmission", "Yes"),
            CarModel("Mercedes C Class", "€68/day", "https://s1.autorating.ru/upload/iblock/17e/17ec1d60858bc16ca4289800b0a75b27.png", "Business", "Automatic Transmission", "Yes"),
            CarModel("Toyota Corolla", "€40/day", "https://toyota-ua.com/uploads/media/dc_site/0001/12/7684767e41d17322912da5ebdf9948eb073f4209.png", "Economy", "Manual Transmission", "Yes"),
            CarModel("Lamborgini", "€500/day", "https://img.freepik.com/premium-photo/purple-lamborghini-with-black-wheel-isolated-white-background_725455-208.jpg", "Luxury", "Manual Transmission", "Yes"),
            CarModel("Ford Focus", "€35/day", "https://images.hgmsites.net/med/2022-ford-ranger-xlt-4wd-supercrew-5-box-side-exterior-view_100840229_m.jpg", "Economy", "Manual Transmission", "No")

        )

        val adapter = CarAdapter(carList) { car ->
            val action = CarListFragmentDirections
                .actionCarListFragmentToCarDetailFragment(
                    carName = car.name,
                    carPrice = car.pricePerDay,
                    carImageUrl = car.imageUrl
                )
            findNavController().navigate(action)
        }
        binding.recyclerViewCars.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewCars.adapter = adapter

    }
}