package com.raithavarta.data.local

import androidx.room.*
import com.raithavarta.data.model.CategoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    @Query("SELECT * FROM crop_categories")
    fun getAllCategories(): Flow<List<CategoryEntity>>

    @Query("SELECT * FROM crop_categories WHERE nameEn = :name")
    fun getCategoryByName(name: String): Flow<CategoryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategories(categories: List<CategoryEntity>)

    @Update
    suspend fun updateCategory(category: CategoryEntity)

    @Delete
    suspend fun deleteCategory(category: CategoryEntity)
}
