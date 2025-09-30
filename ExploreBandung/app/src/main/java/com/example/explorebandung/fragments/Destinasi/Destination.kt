package com.example.explorebandung.fragments.Destinasi

import com.google.android.gms.maps.model.LatLng

data class Destination (
    var namaDestinasi : String,
    var rating : Double,
    var fotoDestinasi : String,
    var coordinate : LatLng,
    var location : String,
)