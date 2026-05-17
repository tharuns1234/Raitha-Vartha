package com.raithavarta.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farming_tips")
data class FarmingTipEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titleEn: String,
    val titleKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val categoryEn: String,
    val categoryKn: String,
    val pestLevelEn: String,
    val pestLevelKn: String,
    val recommendationEn: String,
    val recommendationKn: String,
    val imageUrl: String,
    // Detailed advisory fields
    val fullAdviceEn: String = "",
    val fullAdviceKn: String = "",
    val waterScheduleEn: String = "",
    val waterScheduleKn: String = "",
    val fertilizerScheduleEn: String = "",
    val fertilizerScheduleKn: String = "",
    val preventionEn: String = "",
    val preventionKn: String = "",
    val timingEn: String = "",
    val timingKn: String = "",
    val expertSuggestionsEn: String = "",
    val expertSuggestionsKn: String = ""
)
