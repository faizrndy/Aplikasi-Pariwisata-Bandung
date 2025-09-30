package com.example.explorebandung.fragments.Destinasi

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.explorebandung.databinding.ItemDestinationBinding

class DestinationAdapter(
// buat 2 variabel, data yg akan diterima dari class lain..
    private val listDestinasi : List<Destination>,
    private var onMapClickListener : (Destination) -> Unit
// menggunakan class RecycleView untuk menurukan function bawaaan dari Recycleview. eq: onCreateViewHolder, onBindViewHolder, getItemCount
) : RecyclerView.Adapter<DestinationAdapter.ViewHolder>(){

    // memanggil file layout item destination
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestinationAdapter.ViewHolder {
        val binding = ItemDestinationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    // memberikan data destinasi untuk peritemnya
    override fun onBindViewHolder(holder: DestinationAdapter.ViewHolder, position: Int) {
        holder.OnBindItem(listDestinasi[position])
    }

    // menentukan berapa jumlah destinasi yang akan ditampilkan
// dalam kasus ini, atur jumlahnya bedasarkan jumlah item list yang ada di ListDestinasi
    override fun getItemCount(): Int {
        return listDestinasi.size
    }

    // menentukan bagian mana yang akan ditampilkan, menyisipkan nilai dari class Destination untuk masing masing component
    inner class ViewHolder(val itemDestinationBinding: ItemDestinationBinding) :
        RecyclerView.ViewHolder(itemDestinationBinding.root) {
        fun OnBindItem(destinasi : Destination) {
            itemDestinationBinding.rating.text = destinasi.rating.toString()
            itemDestinationBinding.namaDestinasi.text = destinasi.namaDestinasi
            itemDestinationBinding.location.text = destinasi.location
            Glide.with(itemDestinationBinding.root.context)
                .load(destinasi.fotoDestinasi)
                .into(itemDestinationBinding.destinasiImageItem)

            itemDestinationBinding.viewOnMap.setOnClickListener {
                //ketika tombol map di klik maka, function ini akan mengembalikan data destinasi
                onMapClickListener(destinasi)
            }

            itemDestinationBinding.destinasiImageItem.setOnClickListener{
                onMapClickListener(destinasi)
            }
        }

    }
}