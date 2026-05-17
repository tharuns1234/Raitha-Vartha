package com.raithavarta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.raithavarta.data.repository.FarmingRepository

class ViewModelFactory(private val repository: FarmingRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FarmingViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FarmingViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
