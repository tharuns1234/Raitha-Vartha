package com.raithavarta

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.raithavarta.data.local.AppDatabase
import com.raithavarta.data.repository.FarmingRepository
import com.raithavarta.ui.navigation.AppNavigation
import com.raithavarta.ui.theme.RaithaVartaTheme
import com.raithavarta.utils.DummyData
import com.raithavarta.viewmodel.ViewModelFactory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = AppDatabase.getDatabase(this)
        val repository = FarmingRepository(database.tipDao(), database.storyDao(), database.categoryDao())
        val viewModelFactory = ViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, viewModelFactory)[com.raithavarta.viewmodel.FarmingViewModel::class.java]

        // Seed dummy data if database is empty
        lifecycleScope.launch {
            val tips = repository.allTips.first()
            if (tips.isEmpty()) {
                repository.insertTips(DummyData.tips)
                repository.insertStories(DummyData.stories)
                repository.insertCategories(DummyData.categories)
            }
        }

        enableEdgeToEdge()
        setContent {
            RaithaVartaTheme {
                AppNavigation(viewModel)
            }
        }
    }
}
