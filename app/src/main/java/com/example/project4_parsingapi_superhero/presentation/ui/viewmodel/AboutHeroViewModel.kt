package com.example.project4_parsingapi_superhero.presentation.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project4_parsingapi_superhero.domain.model.AboutHero
import com.example.project4_parsingapi_superhero.domain.usecase.GetAboutHero
import com.example.project4_parsingapi_superhero.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AboutHeroViewModel @Inject constructor(
    private val getAboutHeroUseCase: GetAboutHero
): ViewModel() {
    private val _aboutHero = MutableStateFlow<Resource<AboutHero>>(Resource.Loading())
    val aboutHero:StateFlow<Resource<AboutHero>> = _aboutHero

    fun fetchAboutHero(){
        viewModelScope.launch {
            getAboutHeroUseCase().collect{
                _aboutHero.value =it
            }
        }
    }
}