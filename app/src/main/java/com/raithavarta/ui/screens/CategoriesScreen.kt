package com.raithavarta.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.raithavarta.R
import com.raithavarta.data.model.CategoryEntity
import com.raithavarta.data.model.FarmingTipEntity
import com.raithavarta.ui.navigation.Screen
import com.raithavarta.utils.isKannada
import com.raithavarta.utils.localizedCropName
import com.raithavarta.utils.localizedDescription
import com.raithavarta.utils.localizedTitle
import com.raithavarta.viewmodel.FarmingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(navController: NavController, viewModel: FarmingViewModel) {
    val tips by viewModel.farmingTips.collectAsState()
    val categories by viewModel.cropCategories.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val isKn = isKannada()
    
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = stringResource(R.string.categories),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.padding(16.dp),
            color = MaterialTheme.colorScheme.primary
        )

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                FilterChip(
                    selected = selectedCategory == "All",
                    onClick = { viewModel.setCategory("All") },
                    label = { Text(if (isKn) "ಎಲ್ಲಾ" else "All") },
                    shape = RoundedCornerShape(12.dp)
                )
            }
            items(categories) { category ->
                FilterChip(
                    selected = selectedCategory == category.nameEn,
                    onClick = { 
                        if (selectedCategory == category.nameEn) {
                            navController.navigate(Screen.CategoryDetail.createRoute(category.nameEn))
                        } else {
                            viewModel.setCategory(category.nameEn)
                        }
                    },
                    label = { 
                        Text(
                            text = if (isKn) category.nameKn else category.nameEn,
                            style = MaterialTheme.typography.labelLarge
                        ) 
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(tips) { tip ->
                FarmingTipListItem(
                    tip = tip,
                    onClick = {
                        navController.navigate(Screen.TipDetail.createRoute(tip.id))
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FarmingTipListItem(tip: FarmingTipEntity, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tip.localizedCropName(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = tip.localizedTitle(),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 24.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = tip.localizedDescription(),
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
