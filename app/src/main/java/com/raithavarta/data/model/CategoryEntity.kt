package com.raithavarta.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "crop_categories")
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nameEn: String,
    val nameKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val imageUrl: String,
    // Detailed fields
    val soilEn: String = "",
    val soilKn: String = "",
    val weatherEn: String = "",
    val weatherKn: String = "",
    val waterEn: String = "",
    val waterKn: String = "",
    val fertilizerEn: String = "",
    val fertilizerKn: String = "",
    val pestEn: String = "",
    val pestKn: String = "",
    val harvestEn: String = "",
    val harvestKn: String = "",
    val marketEn: String = "",
    val marketKn: String = "",
    val organicEn: String = "",
    val organicKn: String = "",
    val districtsEn: String = "",
    val districtsKn: String = ""
)
