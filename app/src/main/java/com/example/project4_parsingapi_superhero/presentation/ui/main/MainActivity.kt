package com.example.project4_parsingapi_superhero.presentation.ui.main

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CircleCrop
import com.bumptech.glide.request.RequestOptions
import com.example.project4_parsingapi_superhero.R
import com.example.project4_parsingapi_superhero.databinding.ActivityMainBinding
import com.example.project4_parsingapi_superhero.presentation.ui.viewmodel.AboutHeroViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: AboutHeroViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.fetchAboutHero()
        observeAboutHero()
    }

    private fun observeAboutHero(){
        lifecycleScope.launchWhenCreated {
            viewModel.aboutHero.collect{ result ->
                when(result){
                    is com.example.project4_parsingapi_superhero.utils.Resource.Loading -> {
                        Log.d("UsersViewModel", "Loading...")
                    }
                    is com.example.project4_parsingapi_superhero.utils.Resource.Success -> {
                        val hero = result.data

                        Log.d("AboutHeroViewModel", "Success: ${hero?.id}")

                        Glide.with(this@MainActivity)
                            .load(hero?.url)
                            .apply(RequestOptions().override(88, 88).placeholder(R.drawable.ic_launcher_foreground))
                            .transform(CircleCrop())
                            .into(binding.imageHero)

                        binding.tvName.text = hero?.name
                        binding.tvIntelligence.text = "Intelligence: ${hero?.intelligence}"
                        binding.tvStrength.text = "Strength: ${hero?.strength}"
                        binding.tvSpeed.text = "Speed: ${hero?.speed}"
                        binding.tvDurability.text = "Durability: ${hero?.durability}"
                        binding.tvPower.text = "Power: ${hero?.power}"
                        binding.tvCombat.text = "Combat: ${hero?.combat}"
                        binding.tvGender.text = "Gender: ${hero?.gender}"
                        binding.tvRace.text = "Race: ${hero?.race}"
                        binding.tvHeight.text = "Height: ${hero?.height?.joinToString() ?: "-"}"
                        binding.tvWeight.text = "Weight: ${hero?.weight?.joinToString() ?: "-"}"
                    }
                    is com.example.project4_parsingapi_superhero.utils.Resource.Error -> {
                        Log.e("UsersViewModel", "Error: ${result.message}")
                    }
                }
            }
        }
    }
}