package com.raithavarta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raithavarta.data.model.CategoryEntity
import com.raithavarta.data.model.FarmingTipEntity
import com.raithavarta.data.model.StoryEntity
import com.raithavarta.data.repository.FarmingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class FarmingViewModel(private val repository: FarmingRepository) : ViewModel() {

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory

    val farmingTips: StateFlow<List<FarmingTipEntity>> = _selectedCategory
        .flatMapLatest { category ->
            repository.getTipsByCategory(category)
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val successStories: StateFlow<List<StoryEntity>> = repository.allStories
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val cropCategories: StateFlow<List<CategoryEntity>> = repository.allCategories
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }

    fun getTipById(id: Int): Flow<FarmingTipEntity> {
        return repository.getTipById(id)
    }

    fun getCategoryByName(name: String): Flow<CategoryEntity> {
        return repository.getCategoryByName(name)
    }
}
