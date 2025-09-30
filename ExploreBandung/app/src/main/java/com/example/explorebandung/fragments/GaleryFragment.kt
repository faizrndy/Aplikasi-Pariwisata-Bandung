package com.example.explorebandung.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.explorebandung.databinding.FragmentGaleryBinding

class GaleryFragment : Fragment() {
    lateinit var binding: FragmentGaleryBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentGaleryBinding.inflate(inflater, container, false)
        return binding.root
    }
}