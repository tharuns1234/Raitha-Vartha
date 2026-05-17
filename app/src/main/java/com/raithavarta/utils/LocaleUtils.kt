package com.raithavarta.utils

import androidx.compose.runtime.Composable
import com.raithavarta.data.model.CategoryEntity
import com.raithavarta.data.model.FarmingTipEntity
import com.raithavarta.data.model.StoryEntity
import java.util.Locale

@Composable
fun isKannada(): Boolean {
    return Locale.getDefault().language == "kn"
}

// FarmingTipEntity extensions
@Composable
fun FarmingTipEntity.localizedCropName() = if (isKannada()) categoryKn else categoryEn

@Composable
fun FarmingTipEntity.localizedTitle() = if (isKannada()) titleKn else titleEn

@Composable
fun FarmingTipEntity.localizedDescription() = if (isKannada()) descriptionKn else descriptionEn

@Composable
fun FarmingTipEntity.localizedPestWarning() = if (isKannada()) pestLevelKn else pestLevelEn

@Composable
fun FarmingTipEntity.localizedRecommendation() = if (isKannada()) recommendationKn else recommendationEn

@Composable
fun FarmingTipEntity.localizedFullAdvice() = if (isKannada()) fullAdviceKn else fullAdviceEn

@Composable
fun FarmingTipEntity.localizedWaterSchedule() = if (isKannada()) waterScheduleKn else waterScheduleEn

@Composable
fun FarmingTipEntity.localizedFertilizerSchedule() = if (isKannada()) fertilizerScheduleKn else fertilizerScheduleEn

@Composable
fun FarmingTipEntity.localizedPrevention() = if (isKannada()) preventionKn else preventionEn

@Composable
fun FarmingTipEntity.localizedTiming() = if (isKannada()) timingKn else timingEn

@Composable
fun FarmingTipEntity.localizedExpertSuggestions() = if (isKannada()) expertSuggestionsKn else expertSuggestionsEn

// StoryEntity extensions
@Composable
fun StoryEntity.localizedStory() = if (isKannada()) storyKn else storyEn

// CategoryEntity extensions
@Composable
fun CategoryEntity.localizedName() = if (isKannada()) nameKn else nameEn

@Composable
fun CategoryEntity.localizedOverview() = if (isKannada()) descriptionKn else descriptionEn

@Composable
fun CategoryEntity.localizedSoil() = if (isKannada()) soilKn else soilEn

@Composable
fun CategoryEntity.localizedWeather() = if (isKannada()) weatherKn else weatherEn

@Composable
fun CategoryEntity.localizedWater() = if (isKannada()) waterKn else waterEn

@Composable
fun CategoryEntity.localizedFertilizer() = if (isKannada()) fertilizerKn else fertilizerEn

@Composable
fun CategoryEntity.localizedPest() = if (isKannada()) pestKn else pestEn

@Composable
fun CategoryEntity.localizedHarvest() = if (isKannada()) harvestKn else harvestEn

@Composable
fun CategoryEntity.localizedMarket() = if (isKannada()) marketKn else marketEn

@Composable
fun CategoryEntity.localizedOrganic() = if (isKannada()) organicKn else organicEn

@Composable
fun CategoryEntity.localizedDistricts() = if (isKannada()) districtsKn else districtsEn
