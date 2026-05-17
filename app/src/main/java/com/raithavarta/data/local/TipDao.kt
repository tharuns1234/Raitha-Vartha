package com.raithavarta.data.local

import androidx.room.*
import com.raithavarta.data.model.FarmingTipEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TipDao {
    @Query("SELECT * FROM farming_tips")
    fun getAllTips(): Flow<List<FarmingTipEntity>>

    @Query("SELECT * FROM farming_tips WHERE categoryEn = :category")
    fun getTipsByCategory(category: String): Flow<List<FarmingTipEntity>>

    @Query("SELECT * FROM farming_tips WHERE id = :id")
    fun getTipById(id: Int): Flow<FarmingTipEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTips(tips: List<FarmingTipEntity>)

    @Update
    suspend fun updateTip(tip: FarmingTipEntity)

    @Delete
    suspend fun deleteTip(tip: FarmingTipEntity)
}
