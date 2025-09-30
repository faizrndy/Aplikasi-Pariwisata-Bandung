package com.example.explorebandung

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.explorebandung.databinding.ActivityMainBinding
import com.example.explorebandung.fragments.AboutFragment
import com.example.explorebandung.fragments.Destinasi.DestinationFragment
import com.example.explorebandung.fragments.GaleryFragment
import com.example.explorebandung.fragments.PortalFragment

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Toast.makeText(this, "masuk oncreate", Toast.LENGTH_SHORT).show()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.changeFragment(DestinationFragment())

        binding.bottomMenu.setOnItemSelectedListener { item ->
            when(item.itemId){
                R.id.portal -> {
                    //menampilkan fragment Portal
                    this.changeFragment(PortalFragment())
                    return@setOnItemSelectedListener true //listener menangkap perubahan
                }
                R.id.destinasi -> {
                    this.changeFragment(DestinationFragment())
                    return@setOnItemSelectedListener true
                }
                R.id.galeri -> {
                    this.changeFragment(GaleryFragment())
                    return@setOnItemSelectedListener true
                }
                R.id.tentang -> {
                    this.changeFragment(AboutFragment())
                    return@setOnItemSelectedListener true
                }
            }
            return@setOnItemSelectedListener false
        }
    }

    private fun changeFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
//    override fun onStart() {
//        super.onStart()
//        Toast.makeText(this, "masuk onStart", Toast.LENGTH_SHORT).show()
//    }
//
//    override fun onResume() {
//        super.onResume()
//        Toast.makeText(this, "masuk onResume", Toast.LENGTH_SHORT).show()
//    }
//
//    override fun onPause() {
//        super.onPause()
//        Toast.makeText(this, "masuk OnPause", Toast.LENGTH_SHORT).show()
//    }
//
//    override fun onStop() {
//        super.onStop()
//        Toast.makeText(this, "masuk OnStop", Toast.LENGTH_SHORT).show()
//    }
//
//    override fun onDestroy() {
//        super.onDestroy()
//        Toast.makeText(this, "masuk OnDestroy", Toast.LENGTH_SHORT).show()
//    }
}