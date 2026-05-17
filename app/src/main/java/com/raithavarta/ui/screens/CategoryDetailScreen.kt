package com.raithavarta.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.raithavarta.R
import com.raithavarta.data.model.CategoryEntity
import com.raithavarta.utils.*
import com.raithavarta.viewmodel.FarmingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryDetailScreen(navController: NavController, viewModel: FarmingViewModel, categoryName: String) {
    val category by viewModel.getCategoryByName(categoryName).collectAsState(initial = null)
    val isKn = isKannada()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = categoryName, fontWeight = FontWeight.Bold, fontSize = 24.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(32.dp))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->
        category?.let { safeCategory ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .background(MaterialTheme.colorScheme.background)
            ) {
                // Image Header
                Box(modifier = Modifier.fillMaxWidth().height(280.dp)) {
                    AsyncImage(
                        model = safeCategory.imageUrl,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f)),
                                    startY = 180f
                                )
                            )
                    )
                    Text(
                        text = safeCategory.localizedName(),
                        modifier = Modifier.align(Alignment.BottomStart).padding(24.dp),
                        color = Color.White,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 36.sp
                    )
                }

                Column(modifier = Modifier.padding(20.dp)) {
                    DetailSection(
                        title = if (isKn) "ಬೆಳೆಯ ಅವಲೋಕನ" else "Crop Overview",
                        content = safeCategory.localizedOverview(),
                        icon = Icons.Default.Info
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    
                    DetailSection(
                        title = if (isKn) "ಮಣ್ಣಿನ ಅವಶ್ಯಕತೆ" else "Soil Requirements",
                        content = safeCategory.localizedSoil(),
                        icon = Icons.Default.Landscape
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ಹವಾಮಾನ" else "Weather Suitability",
                        content = safeCategory.localizedWeather(),
                        icon = Icons.Default.WbSunny
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ನೀರಿನ ಅವಶ್ಯಕತೆ" else "Water Requirements",
                        content = safeCategory.localizedWater(),
                        icon = Icons.Default.WaterDrop
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ಗೊಬ್ಬರ ಶಿಫಾರಸು" else "Fertilizer Recommendation",
                        content = safeCategory.localizedFertilizer(),
                        icon = Icons.Default.Agriculture
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ಕೀಟ ಮತ್ತು ರೋಗ ನಿರ್ವಹಣೆ" else "Pest & Disease Management",
                        content = safeCategory.localizedPest(),
                        icon = Icons.Default.BugReport
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ಸಾವಯವ ಕೃಷಿ ಸಲಹೆಗಳು" else "Organic Farming Tips",
                        content = safeCategory.localizedOrganic(),
                        icon = Icons.Default.NaturePeople
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ಕೊಯ್ಲಿನ ಸಮಯ" else "Harvest Time",
                        content = safeCategory.localizedHarvest(),
                        icon = Icons.Default.EventAvailable
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ಮಾರುಕಟ್ಟೆ ಸಲಹೆಗಳು" else "Market Tips",
                        content = safeCategory.localizedMarket(),
                        icon = Icons.Default.Storefront
                    )
                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ಶಿಫಾರಸು ಮಾಡಿದ ಜಿಲ್ಲೆಗಳು" else "District Recommendations",
                        content = safeCategory.localizedDistricts(),
                        icon = Icons.Default.Map
                    )
                    
                    Spacer(modifier = Modifier.height(60.dp))
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }
    }
}
