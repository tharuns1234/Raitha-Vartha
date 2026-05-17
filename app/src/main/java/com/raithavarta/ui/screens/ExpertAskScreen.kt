package com.raithavarta.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.raithavarta.R
import com.raithavarta.utils.isKannada
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpertAskScreen() {
    var cropIssue by remember { mutableStateOf("") }
    var aiResponse by remember { mutableStateOf<String?>(null) }
    var isAnalyzing by remember { mutableStateOf(false) }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var validationError by remember { mutableStateOf<String?>(null) }
    
    val isKn = isKannada()
    val scrollState = rememberScrollState()

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            selectedImageUri = uri
            validationError = null
            aiResponse = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Text(
            text = stringResource(R.string.ask_expert),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.Start)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.upload_desc),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.align(Alignment.Start),
            lineHeight = 22.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Image Selection Area
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp),
            shape = RoundedCornerShape(28.dp),
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            onClick = { if (!isAnalyzing) launcher.launch("image/*") }
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                if (selectedImageUri == null) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.AddPhotoAlternate,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.upload_button),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                } else {
                    AsyncImage(
                        model = selectedImageUri,
                        contentDescription = "Selected Crop",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    
                    // Clear Button
                    if (!isAnalyzing) {
                        IconButton(
                            onClick = { selectedImageUri = null; aiResponse = null; validationError = null },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(12.dp)
                                .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = "Clear", tint = Color.White)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Input Field
        OutlinedTextField(
            value = cropIssue,
            onValueChange = { cropIssue = it; validationError = null },
            label = { Text(stringResource(R.string.describe_issue)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            leadingIcon = { Icon(Icons.Default.ChatBubbleOutline, contentDescription = null) },
            enabled = !isAnalyzing,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline
            )
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Validation Error Display
        AnimatedVisibility(
            visible = validationError != null,
            enter = slideInVertically() + fadeIn(),
            exit = slideOutVertically() + fadeOut()
        ) {
            validationError?.let {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    modifier = Modifier.padding(bottom = 16.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.ErrorOutline, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = it, color = MaterialTheme.colorScheme.onErrorContainer, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Action Button
        Button(
            onClick = {
                if (selectedImageUri == null) {
                    validationError = if (isKn) "ದಯವಿಟ್ಟು ಮೊದಲು ಚಿತ್ರವನ್ನು ಆಯ್ಕೆಮಾಡಿ" else "Please select an image first"
                    return@Button
                }
                
                isAnalyzing = true
                aiResponse = null
                validationError = null
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            enabled = !isAnalyzing,
            shape = RoundedCornerShape(18.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            if (isAnalyzing) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White, strokeWidth = 3.dp)
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = stringResource(R.string.analyzing), fontWeight = FontWeight.Bold)
            } else {
                Icon(Icons.Default.AutoAwesome, contentDescription = null)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.analyze_ai),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Mock Analysis Logic with Plant/Leaf Validation
        LaunchedEffect(isAnalyzing) {
            if (isAnalyzing) {
                delay(3000)
                
                // Professional Validation Mock
                val uriString = selectedImageUri.toString().lowercase()
                val invalidKeywords = listOf("car", "person", "human", "face", "bike", "building", "dog", "cat")
                val isPlantImage = invalidKeywords.none { uriString.contains(it) }
                
                if (isPlantImage) {
                    aiResponse = if (isKn) {
                        "ರೋಗದ ಹೆಸರು: ಶಿಲೀಂಧ್ರ ಎಲೆ ಚುಕ್ಕೆ ರೋಗ (Fungal Leaf Spot)\n\n" +
                        "ತಜ್ಞರ ಶಿಫಾರಸುಗಳು:\n" +
                        "೧. ಬೇವಿನ ಎಣ್ಣೆ ದ್ರಾವಣವನ್ನು (೫ ಮಿಲಿ/ಲೀಟರ್) ತಕ್ಷಣ ಸಿಂಪಡಿಸಿ.\n" +
                        "೨. ಎಲೆಗಳ ಮೇಲೆ ನೇರವಾಗಿ ನೀರು ಸುರಿಯುವುದನ್ನು ತಪ್ಪಿಸಿ.\n" +
                        "೩. ಸೋಂಕಿತ ಎಲೆಗಳನ್ನು ಕಿತ್ತು ನಾಶಪಡಿಸಿ.\n" +
                        "೪. ಗಿಡಗಳ ನಡುವೆ ಉತ್ತಮ ಗಾಳಿ ಸಂಚಾರಕ್ಕೆ ಅವಕಾಶ ಮಾಡಿಕೊಡಿ."
                    } else {
                        "Diagnosis: Fungal Leaf Spot Disease Detected\n\n" +
                        "Expert Recommendations:\n" +
                        "1. Spray Neem Oil solution (5ml/L) immediately.\n" +
                        "2. Avoid overhead watering to prevent fungal spread.\n" +
                        "3. Remove and burn infected leaves safely.\n" +
                        "4. Ensure proper spacing for better air circulation."
                    }
                } else {
                    validationError = if (isKn) {
                        "ದಯವಿಟ್ಟು ಸರಿಯಾದ ಬೆಳೆ ಅಥವಾ ಎಲೆಯ ಚಿತ್ರವನ್ನು ಅಪ್‌ಲೋಡ್ ಮಾಡಿ."
                    } else {
                        "Please upload a valid crop or leaf image."
                    }
                }
                isAnalyzing = false
            }
        }

        // Result Display
        AnimatedVisibility(
            visible = aiResponse != null,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            aiResponse?.let { response ->
                Card(
                    modifier = Modifier
                        .padding(top = 32.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.TipsAndUpdates,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = stringResource(R.string.ai_response),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Black,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), thickness = 1.dp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = response,
                            style = MaterialTheme.typography.bodyLarge,
                            lineHeight = 28.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(60.dp))
    }
}
