package com.example.ui.screens.ai

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ai.model.ScenarioDifficulty
import com.example.ai.model.ScenarioTheme
import com.example.ui.components.LuxuryCard
import com.example.ui.components.PremiumAppBackground
import com.example.ui.components.PremiumHeaderBanner
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ChampagneGoldLight
import com.example.ui.theme.ChampagneGoldSoft
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.Gold100
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold700
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.SuccessGreen
import com.example.viewmodel.ArabicScenarioGeneratorViewModel
import com.example.viewmodel.ScenarioGenerationUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScenarioGeneratorScreen(
    viewModel: ArabicScenarioGeneratorViewModel,
    onBackToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val selectedTheme by viewModel.selectedTheme.collectAsState()
    val selectedDifficulty by viewModel.selectedDifficulty.collectAsState()
    val customDetail by viewModel.customSituationDetail.collectAsState()
    val characterGender by viewModel.characterGenderPreference.collectAsState()

    val isDark = isSystemInDarkTheme()
    val emeraldAccent = if (isDark) Emerald200 else Emerald800
    val goldAccent = if (isDark) Gold400 else Gold700

    BackHandler {
        if (uiState is ScenarioGenerationUiState.Active) {
            viewModel.resetToThemeSelection()
        } else {
            onBackToHome()
        }
    }

    PremiumAppBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .testTag("scenario_generator_screen")
        ) {
            // Luxury Royal Emerald & Gold Top App Bar
            PremiumHeaderBanner(applyStatusBarsPadding = true) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            if (uiState is ScenarioGenerationUiState.Active) {
                                viewModel.resetToThemeSelection()
                            } else {
                                onBackToHome()
                            }
                        },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.14f))
                                .border(1.dp, ChampagneGold, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = ChampagneGoldLight,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Generator Simulasi AI",
                                fontFamily = DisplayFontFamily,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "Didukung oleh Firebase AI SDK (Gemini)",
                                fontSize = 11.sp,
                                color = ChampagneGoldLight
                            )
                        }
                    }
                }
            }

            when (val state = uiState) {
                is ScenarioGenerationUiState.Idle -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .navigationBarsPadding(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            Text(
                                text = "Pilih Tema Simulasi Nyata",
                                fontFamily = DisplayFontFamily,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }

                        // Grid of Themes
                        items(ScenarioTheme.ALL_THEMES) { theme ->
                            val isSelected = selectedTheme.id == theme.id
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable { viewModel.selectTheme(theme) }
                                    .testTag("theme_card_${theme.id}"),
                                shape = RoundedCornerShape(18.dp),
                                border = BorderStroke(
                                    width = if (isSelected) 1.8.dp else 1.dp,
                                    color = if (isSelected) ChampagneGold else GoldBorderSubtle
                                ),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) {
                                        if (isDark) Emerald900.copy(alpha = 0.7f) else Emerald100.copy(alpha = 0.5f)
                                    } else {
                                        MaterialTheme.colorScheme.surface
                                    }
                                ),
                                elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 2.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clip(CircleShape)
                                            .background(if (isSelected) Emerald800 else Emerald100)
                                            .border(1.5.dp, ChampagneGold.copy(alpha = 0.7f), CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(text = theme.icon, fontSize = 24.sp)
                                    }

                                    Spacer(modifier = Modifier.width(14.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = theme.nameAr,
                                                fontFamily = ArabicFontFamily,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 18.sp,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "(${theme.nameId})",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = theme.description,
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            lineHeight = 16.sp
                                        )
                                    }
                                }
                            }
                        }

                        // Difficulty Selection
                        item {
                            Text(
                                text = "Tingkat Kesulitan",
                                fontFamily = DisplayFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ScenarioDifficulty.entries.forEach { diff ->
                                    val isSel = selectedDifficulty == diff
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .heightIn(min = 52.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { viewModel.selectDifficulty(diff) },
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, if (isSel) ChampagneGold else GoldBorderSubtle),
                                        color = if (isSel) Gold700 else MaterialTheme.colorScheme.surface
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(vertical = 10.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = diff.labelAr,
                                                fontFamily = ArabicFontFamily,
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = diff.levelCode,
                                                fontSize = 10.sp,
                                                color = if (isSel) ChampagneGoldLight else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Character Gender Selection (Context Audio)
                        item {
                            Text(
                                text = "Karakter & Suara Penutur",
                                fontFamily = DisplayFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Pilih vokal bahasa Arab otentik (Pria atau Wanita)",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val genders = listOf(
                                    Triple("AUTO", "Otomatis", "🎭"),
                                    Triple("MALE", "Pria (Fahad)", "🧔"),
                                    Triple("FEMALE", "Wanita (Maryam)", "🧕")
                                )
                                genders.forEach { (code, label, icon) ->
                                    val isSel = characterGender == code
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .heightIn(min = 48.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { viewModel.setCharacterGender(code) },
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, if (isSel) ChampagneGold else GoldBorderSubtle),
                                        color = if (isSel) {
                                            if (code == "FEMALE") Color(0xFFBE185D) else Emerald800
                                        } else {
                                            MaterialTheme.colorScheme.surface
                                        }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Text(text = icon, fontSize = 16.sp)
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = label,
                                                fontSize = 11.sp,
                                                fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                                color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Optional Custom Scenario Details
                        item {
                            Text(
                                text = "Detail Situasi Tambahan (Opsional)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = customDetail,
                                onValueChange = { viewModel.setCustomDetail(it) },
                                placeholder = { Text("Contoh: Situasi kehilangan koper di klaim bagasi bandara...") },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp)
                            )
                        }

                        // Generate Action Button
                        item {
                            Spacer(modifier = Modifier.height(6.dp))
                            Button(
                                onClick = { viewModel.generateScenarioWithFirebaseAi() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .testTag("generate_scenario_btn"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Emerald800)
                            ) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = ChampagneGoldLight)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "✨ Buat Simulasi Skenario Baru",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                }

                is ScenarioGenerationUiState.Generating -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .navigationBarsPadding()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        LuxuryCard(
                            modifier = Modifier.fillMaxWidth(),
                            borderColor = ChampagneGold.copy(alpha = 0.45f)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                CircularProgressIndicator(color = ChampagneGold, modifier = Modifier.size(52.dp))
                                Text(
                                    text = "Sedang menyusun simulasi percakapan nyata dengan AI...",
                                    fontFamily = DisplayFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 17.sp,
                                    color = emeraldAccent,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = state.statusMessage,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                is ScenarioGenerationUiState.Active -> {
                    var userResponseText by remember(state.currentStageIndex) { mutableStateOf("") }
                    val currentStage = state.scenario.stages.getOrNull(state.currentStageIndex)

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .navigationBarsPadding()
                            .padding(16.dp)
                    ) {
                        // Scenario Header Luxury Card
                        LuxuryCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 18.dp,
                            borderColor = ChampagneGold.copy(alpha = 0.45f)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = if (isDark) Emerald900 else Emerald100,
                                        shape = RoundedCornerShape(8.dp),
                                        border = BorderStroke(1.dp, GoldBorderSubtle)
                                    ) {
                                        Text(
                                            text = state.scenario.locationNameAr,
                                            fontFamily = ArabicFontFamily,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = emeraldAccent,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }

                                    Text(
                                        text = "Tahap ${state.currentStageIndex + 1} dari ${state.scenario.stages.size}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = goldAccent
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = state.scenario.titleAr,
                                    fontFamily = ArabicFontFamily,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Text(
                                    text = state.scenario.situationBackgroundAr,
                                    fontFamily = ArabicFontFamily,
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    lineHeight = 18.sp
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                LinearProgressIndicator(
                                    progress = { (state.currentStageIndex + 1).toFloat() / state.scenario.stages.size },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(5.dp)
                                        .clip(RoundedCornerShape(3.dp)),
                                    color = ChampagneGold,
                                    trackColor = GoldBorderSubtle
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Conversation / Dialogue Stream
                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(state.conversationHistory) { turn ->
                                val isAi = turn.speakerRole == "AI"
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = if (isAi) Arrangement.Start else Arrangement.End
                                ) {
                                    Card(
                                        shape = RoundedCornerShape(
                                            topStart = 16.dp,
                                            topEnd = 16.dp,
                                            bottomStart = if (isAi) 4.dp else 16.dp,
                                            bottomEnd = if (isAi) 16.dp else 4.dp
                                        ),
                                        border = BorderStroke(
                                            1.dp,
                                            if (isAi) GoldBorderSubtle else ChampagneGold.copy(alpha = 0.55f)
                                        ),
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (isAi) MaterialTheme.colorScheme.surface else Emerald900
                                        ),
                                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                        modifier = Modifier.fillMaxWidth(0.85f)
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(
                                                    text = turn.speakerNameAr,
                                                    fontFamily = ArabicFontFamily,
                                                    fontSize = 13.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isAi) goldAccent else ChampagneGoldLight
                                                )
                                                Row(
                                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Surface(
                                                        onClick = { viewModel.playAudio(turn.textAr, forceFemale = false) },
                                                        shape = CircleShape,
                                                        color = Emerald100,
                                                        border = BorderStroke(1.dp, GoldBorderSubtle),
                                                        modifier = Modifier.size(30.dp)
                                                    ) {
                                                        Box(contentAlignment = Alignment.Center) {
                                                            Text(text = "🧔", fontSize = 13.sp)
                                                        }
                                                    }

                                                    Surface(
                                                        onClick = { viewModel.playAudio(turn.textAr, forceFemale = true) },
                                                        shape = CircleShape,
                                                        color = Color(0xFFFCE7F3),
                                                        border = BorderStroke(1.dp, GoldBorderSubtle),
                                                        modifier = Modifier.size(30.dp)
                                                    ) {
                                                        Box(contentAlignment = Alignment.Center) {
                                                            Text(text = "🧕", fontSize = 13.sp)
                                                        }
                                                    }
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(4.dp))

                                            Text(
                                                text = turn.textAr,
                                                fontFamily = ArabicFontFamily,
                                                fontSize = 18.sp,
                                                lineHeight = 28.sp,
                                                color = if (isAi) MaterialTheme.colorScheme.onSurface else Color.White
                                            )

                                            if (turn.textId.isNotBlank()) {
                                                Spacer(modifier = Modifier.height(4.dp))
                                                Text(
                                                    text = turn.textId,
                                                    fontSize = 11.sp,
                                                    color = if (isAi) MaterialTheme.colorScheme.onSurfaceVariant else ChampagneGoldLight.copy(alpha = 0.85f)
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // Target Goal Card for Current Stage
                            currentStage?.let { stage ->
                                item {
                                    Surface(
                                        color = if (isDark) Color(0xFF231D0F) else ChampagneGoldSoft,
                                        shape = RoundedCornerShape(14.dp),
                                        border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.5f)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(
                                                text = "🎯 Target Anda pada Tahap Ini:",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 11.sp,
                                                color = goldAccent
                                            )
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = stage.userGoalDescription,
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }

                            // Stage Feedback if evaluated
                            if (state.isStageEvaluated && state.feedbackAr != null) {
                                item {
                                    Surface(
                                        color = SuccessGreen.copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(14.dp),
                                        border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.45f)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = state.feedbackAr,
                                                fontFamily = ArabicFontFamily,
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.Medium,
                                                color = if (isDark) Emerald200 else SuccessGreen
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Suggested Quick Response Chips
                        currentStage?.suggestedResponsesAr?.let { responses ->
                            if (!state.isStageEvaluated) {
                                LazyRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(responses) { resp ->
                                        Surface(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(10.dp))
                                                .clickable { userResponseText = resp },
                                            shape = RoundedCornerShape(10.dp),
                                            border = BorderStroke(1.dp, GoldBorderSubtle),
                                            color = MaterialTheme.colorScheme.surface
                                        ) {
                                            Text(
                                                text = resp,
                                                fontFamily = ArabicFontFamily,
                                                fontSize = 14.sp,
                                                color = emeraldAccent,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                        }

                        // Input Row or Next Stage Action
                        if (!state.isStageEvaluated) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = userResponseText,
                                    onValueChange = { userResponseText = it },
                                    placeholder = { Text("Ketik respon bahasa Arab Anda...") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("scenario_user_input"),
                                    shape = RoundedCornerShape(16.dp)
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                IconButton(
                                    onClick = {
                                        if (userResponseText.isNotBlank()) {
                                            viewModel.submitUserTurn(userResponseText)
                                        }
                                    },
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(Emerald800)
                                        .border(1.5.dp, ChampagneGold, CircleShape)
                                        .testTag("scenario_send_btn")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.Send,
                                        contentDescription = "Kirim",
                                        tint = Color.White
                                    )
                                }
                            }
                        } else {
                            Button(
                                onClick = { viewModel.advanceToNextStage() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("scenario_next_stage_btn"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Gold700)
                            ) {
                                Text(
                                    text = if (state.currentStageIndex + 1 < state.scenario.stages.size) "Lanjut ke Tahap Berikutnya ▶" else "Selesaikan Simulasi & Klaim Poin ★",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                is ScenarioGenerationUiState.Completed -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .navigationBarsPadding()
                            .verticalScroll(rememberScrollState())
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .size(82.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        colors = listOf(ChampagneGoldLight, Gold100)
                                    )
                                )
                                .border(2.5.dp, ChampagneGold, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "🎉", fontSize = 38.sp)
                        }

                        Text(
                            text = "Selamat! Simulasi Berhasil Diselesaikan",
                            fontFamily = DisplayFontFamily,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold,
                            color = emeraldAccent,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "مُبَارَكٌ! أَتْمَمْتَ المَوْقِفَ بِنَجَاحٍ!",
                            fontFamily = ArabicFontFamily,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = goldAccent
                        )

                        Text(
                            text = state.scenario.titleAr,
                            fontFamily = ArabicFontFamily,
                            fontSize = 17.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        LuxuryCard(
                            modifier = Modifier.fillMaxWidth(),
                            cornerRadius = 18.dp
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "📚 Kosakata yang Dipelajari:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                state.scenario.targetVocabulary.forEach { (word, meaning) ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 3.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = word,
                                            fontFamily = ArabicFontFamily,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = emeraldAccent
                                        )
                                        Text(
                                            text = meaning,
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 10.dp),
                                    color = GoldBorderSubtle
                                )

                                Text(
                                    text = "💡 Wawasan Budaya & Etika Berbahasa:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = goldAccent
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = state.scenario.culturalEtiquetteTip,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Button(
                            onClick = { viewModel.resetToThemeSelection() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Emerald800)
                        ) {
                            Icon(Icons.Default.Replay, contentDescription = null, tint = ChampagneGoldLight)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Buat Skenario Lainnya", color = Color.White, fontWeight = FontWeight.Bold)
                        }

                        TextButton(
                            onClick = onBackToHome,
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Text("Kembali ke Beranda", color = emeraldAccent, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                is ScenarioGenerationUiState.Error -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .navigationBarsPadding()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        LuxuryCard(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(text = "⚠️", fontSize = 36.sp)
                                Text(
                                    text = state.errorMessage,
                                    color = ErrorRed,
                                    fontSize = 14.sp,
                                    textAlign = TextAlign.Center
                                )
                                Button(
                                    onClick = { viewModel.resetToThemeSelection() },
                                    colors = ButtonDefaults.buttonColors(containerColor = Emerald800),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.heightIn(min = 48.dp)
                                ) {
                                    Text("Kembali ke Pilihan Tema", color = Color.White)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
