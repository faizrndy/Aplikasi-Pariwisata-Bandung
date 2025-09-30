package com.example.explorebandung.fragments.Destinasi

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import com.example.explorebandung.databinding.FragmentDestinationBinding
import com.google.android.gms.maps.model.LatLng
import kotlin.math.abs

class DestinationFragment : Fragment() {

    lateinit var binding: FragmentDestinationBinding
    private val destinationImage = arrayListOf(
        "https://i.pinimg.com/736x/90/f7/3e/90f73eed044d89eedcc82fbfcba7bf90.jpg",
        "https://pin.it/1aEQIFG0o",
        "https://pin.it/pSAnD0T0i",
        "https://pin.it/759zsq8X0",

    )
    private val destinationName = arrayListOf(
        "Braga",
        "Gedung Merdeka",
        "Gedung Sate",
        "Masjid Al Jabar",
    )

    private val destinationLocation = arrayListOf(
        "Jl. Braga",
        "Jl. Asia Afrika",
        "Jl. Diponegoro No.22, Kota Bandung",
        "Jl. Cimincrang No.14, Kota Bandung",

    )

    private val destinationLatLng = arrayListOf(
        LatLng(-7.7520211, 110.4925099),
        LatLng(-7.809798, 110.359054),
        LatLng(-7.7828609, 110.3583181),
        LatLng(-7.5407175, 110.4457241),
    )
    private val destinationRating = arrayListOf(
        4.5,
        4.6,
        4.8,
        4.4,
    )
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentDestinationBinding.inflate(inflater, container, false)
        // Inflate the layout for this fragment
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//  Buat wadah untuk list destinasi
        val listDestinasi = arrayListOf<Destination>()


        // input satu persatu data destination dengan menggunakan mapIndexed
        destinationImage.mapIndexed {index, image ->
            val destinasi = Destination(
                destinationName[index],
                destinationRating[index],
                image,
                destinationLatLng[index],
                destinationLocation[index]
            )
            listDestinasi.add(destinasi)
        }
        val adapter = DestinationAdapter(listDestinasi){
// pindah ke halaman MapsViewActivity
        }

//      Menerapkan adapter ke viewpagenya
        binding.viewPagerSlider.adapter = adapter
//      atur padding dan children untuk viewpagenya
        binding.viewPagerSlider.clipToPadding = false
        binding.viewPagerSlider.clipChildren = false
        //      atur batas gambar dalam satu screen
        binding.viewPagerSlider.offscreenPageLimit = 3

//      atur item destinasi yang pertama ditampilkan, contoh item destinasi yang pertama (index ke 0)
//      overscrollmode untuk mengatur bagaimana animasi ditampilkan ketika swipe di posisi item destinasi yang paling awal/akhir
        binding.viewPagerSlider.getChildAt(0).overScrollMode = RecyclerView.OVER_SCROLL_NEVER


//      untuk membuat animasi zoom pada saat slide menggunakan CompositePageTransformer
        val compositePageTransformer = CompositePageTransformer()
        compositePageTransformer.addTransformer(MarginPageTransformer(20))
        compositePageTransformer.addTransformer { page, position ->
            val r = 1 - abs(position)
            page.scaleY = 0.85f + r * 0.15f
        }

        binding.viewPagerSlider.setPageTransformer(compositePageTransformer)
    }
}