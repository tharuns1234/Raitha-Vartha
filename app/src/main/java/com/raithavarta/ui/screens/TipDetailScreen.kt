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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.raithavarta.R
import com.raithavarta.data.model.FarmingTipEntity
import com.raithavarta.utils.*
import com.raithavarta.viewmodel.FarmingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TipDetailScreen(navController: NavController, viewModel: FarmingViewModel, tipId: Int) {
    val tip by viewModel.getTipById(tipId).collectAsState(initial = null)
    val isKn = isKannada()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isKn) "ಕೃಷಿ ಸಲಹೆ" else "Farming Advisory", fontWeight = FontWeight.Bold, fontSize = 24.sp) },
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
        tip?.let { safeTip ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .background(MaterialTheme.colorScheme.background)
            ) {
                // Header Image
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                ) {
                    AsyncImage(
                        model = safeTip.imageUrl,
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
                                    startY = 200f
                                )
                            )
                    )
                    Text(
                        text = safeTip.localizedCropName(),
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(24.dp),
                        color = Color.White,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 32.sp
                    )
                }

                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = safeTip.localizedTitle(),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.primary,
                        lineHeight = 34.sp
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    DetailSection(
                        title = if (isKn) "ಪೂರ್ಣ ವಿವರಣೆ" else "Full Explanation",
                        content = safeTip.localizedFullAdvice().ifEmpty { safeTip.localizedDescription() },
                        icon = Icons.Default.MenuBook
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ನೀರುಣಿಸುವ ವೇಳಾಪಟ್ಟಿ" else "Watering Schedule",
                        content = safeTip.localizedWaterSchedule().ifEmpty { if (isKn) "ಬೆಳೆಗೆ ಅಗತ್ಯವಿರುವಂತೆ ನೀರುಣಿಸಿ" else "Water as per crop requirement" },
                        icon = Icons.Default.WaterDrop
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ಗೊಬ್ಬರ ವಿವರಗಳು" else "Fertilizer Details",
                        content = safeTip.localizedFertilizerSchedule().ifEmpty { if (isKn) "ಸಾವಯವ ಗೊಬ್ಬರಗಳನ್ನು ಬಳಸಿ" else "Use organic fertilizers" },
                        icon = Icons.Default.Agriculture
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ರೋಗ ತಡೆಗಟ್ಟುವ ವಿಧಾನಗಳು" else "Prevention Methods",
                        content = safeTip.localizedPrevention().ifEmpty { if (isKn) "ಸರಿಯಾದ ಅಂತರ ಮತ್ತು ಸ್ವಚ್ಛತೆ ಕಾಪಾಡಿ" else "Maintain proper spacing and cleanliness" },
                        icon = Icons.Default.Shield
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    DetailSection(
                        title = if (isKn) "ಸೂಕ್ತ ಸಮಯ" else "Recommended Timing",
                        content = safeTip.localizedTiming().ifEmpty { if (isKn) "ಮುಂಜಾನೆ ಅಥವಾ ಸಾಯಂಕಾಲ" else "Early morning or evening" },
                        icon = Icons.Default.Schedule
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Expert Advice Section
                    AdviceCard(
                        title = if (isKn) "ತಜ್ಞರ ಸಲಹೆಗಳು" else "Expert Suggestions",
                        advice = safeTip.localizedExpertSuggestions().ifEmpty { if (isKn) "ಹೆಚ್ಚಿನ ಮಾಹಿತಿಗಾಗಿ ಕೃಷಿ ಸಹಾಯವಾಣಿಗೆ ಕರೆ ಮಾಡಿ" else "Call agriculture helpline for more info" },
                        icon = Icons.Default.SupportAgent
                    )
                    
                    Spacer(modifier = Modifier.height(60.dp))
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun DetailSection(title: String, content: String, icon: ImageVector) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title, 
                    style = MaterialTheme.typography.titleLarge, 
                    fontWeight = FontWeight.ExtraBold, 
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = content,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun InfoCard(modifier: Modifier, title: String, content: String, icon: ImageVector, containerColor: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(28.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Black)
            Text(text = content, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
fun AdviceCard(title: String, advice: String, icon: ImageVector) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(modifier = Modifier.padding(24.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(48.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(20.dp))
            Column {
                Text(
                    text = title, 
                    style = MaterialTheme.typography.headlineSmall, 
                    fontWeight = FontWeight.Black, 
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = advice, 
                    style = MaterialTheme.typography.bodyLarge, 
                    fontWeight = FontWeight.ExtraBold, 
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    lineHeight = 26.sp
                )
            }
        }
    }
}
