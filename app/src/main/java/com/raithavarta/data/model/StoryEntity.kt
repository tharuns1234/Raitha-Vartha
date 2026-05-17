package com.raithavarta.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "success_stories")
data class StoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val farmerName: String,
    val village: String,
    val storyEn: String,
    val storyKn: String,
    val beforeResult: String,
    val afterResult: String,
    val imageUrl: String
)
