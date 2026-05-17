package com.raithavarta.data.repository

import com.raithavarta.data.local.CategoryDao
import com.raithavarta.data.local.StoryDao
import com.raithavarta.data.local.TipDao
import com.raithavarta.data.model.CategoryEntity
import com.raithavarta.data.model.FarmingTipEntity
import com.raithavarta.data.model.StoryEntity
import kotlinx.coroutines.flow.Flow

class FarmingRepository(
    private val tipDao: TipDao,
    private val storyDao: StoryDao,
    private val categoryDao: CategoryDao,
) {
    val allTips: Flow<List<FarmingTipEntity>> = tipDao.getAllTips()
    val allStories: Flow<List<StoryEntity>> = storyDao.getAllStories()
    val allCategories: Flow<List<CategoryEntity>> = categoryDao.getAllCategories()

    fun getTipsByCategory(category: String): Flow<List<FarmingTipEntity>> {
        return if (category == "All") {
            tipDao.getAllTips()
        } else {
            tipDao.getTipsByCategory(category)
        }
    }

    fun getTipById(id: Int): Flow<FarmingTipEntity> {
        return tipDao.getTipById(id)
    }

    fun getCategoryByName(name: String): Flow<CategoryEntity> {
        return categoryDao.getCategoryByName(name)
    }

    suspend fun insertTips(tips: List<FarmingTipEntity>) {
        tipDao.insertTips(tips)
    }

    suspend fun insertStories(stories: List<StoryEntity>) {
        storyDao.insertStories(stories)
    }

    suspend fun insertCategories(categories: List<CategoryEntity>) {
        categoryDao.insertCategories(categories)
    }
}
