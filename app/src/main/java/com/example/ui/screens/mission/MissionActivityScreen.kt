package com.example.ui.screens.mission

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
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.speech.SpeechEvaluationResult
import com.example.ui.components.ArabicAudioPlayer
import com.example.ui.components.HintCard
import com.example.ui.components.LuxuryCard
import com.example.ui.components.PremiumAppBackground
import com.example.ui.components.PremiumHeaderBanner
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ChampagneGoldLight
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.Gold700
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.SuccessGreen
import com.example.viewmodel.MainViewModel
import com.example.viewmodel.ScreenState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MissionActivityScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val mission by viewModel.activeMission.collectAsState()
    val activityIndex by viewModel.currentActivityIndex.collectAsState()
    val hintLevel by viewModel.revealedHintLevel.collectAsState()
    val selectedChips by viewModel.selectedSentenceChips.collectAsState()
    val isMicListening by viewModel.speechService.isListening.collectAsState()
    val lastSpeechResult by viewModel.lastSpeechResult.collectAsState()

    val isDark = isSystemInDarkTheme()
    val emeraldAccent = if (isDark) Emerald200 else Emerald800

    BackHandler {
        viewModel.navigateTo(ScreenState.WORLD_MAP)
    }

    if (mission == null) {
        viewModel.navigateTo(ScreenState.WORLD_MAP)
        return
    }

    val currentMission = mission!!
    val currentAct = currentMission.activities.getOrNull(activityIndex)
    if (currentAct == null) {
        viewModel.navigateTo(ScreenState.WORLD_MAP)
        return
    }

    var selectedOption by remember(activityIndex) { mutableStateOf<String?>(null) }
    var typedArabicAnswer by remember(activityIndex) { mutableStateOf("") }
    var useTypingFallback by remember(activityIndex) { mutableStateOf(false) }

    var feedbackMessage by remember(activityIndex) { mutableStateOf<String?>(null) }
    var isAnswerCorrect by remember(activityIndex) { mutableStateOf(false) }
    var isFeedbackVisible by remember(activityIndex) { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    PremiumAppBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .testTag("mission_activity_screen")
        ) {
            // Luxury Royal Emerald & Gold Top App Bar
            PremiumHeaderBanner(applyStatusBarsPadding = true) {
                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = { viewModel.navigateTo(ScreenState.WORLD_MAP) },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Kembali",
                                tint = Color.White
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = currentMission.titleAr,
                                fontFamily = ArabicFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color.White
                            )
                            Text(
                                text = "Aktivitas ${activityIndex + 1} dari ${currentMission.activities.size}",
                                fontSize = 11.sp,
                                color = ChampagneGoldLight
                            )
                        }

                        Surface(
                            color = Color.White.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.6f))
                        ) {
                            Text(
                                text = "+${currentMission.xp} XP",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = ChampagneGoldLight,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LinearProgressIndicator(
                        progress = { (activityIndex + 1).toFloat() / currentMission.activities.size },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = ChampagneGold,
                        trackColor = Color.White.copy(alpha = 0.22f)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 840.dp)
                        .fillMaxWidth()
                        .verticalScroll(scrollState)
                        .navigationBarsPadding()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Audio Player for contextual listening / spoken line
                    if (currentAct.audioTextAr.isNotBlank()) {
                        ArabicAudioPlayer(
                            textAr = currentAct.audioTextAr,
                            speakerId = currentAct.speakerId,
                            speakerNameAr = currentAct.speakerNameAr,
                            audioService = viewModel.audioService
                        )
                    }

                    // Prompt Question Luxury Card
                    LuxuryCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = currentAct.promptAr,
                                fontFamily = ArabicFontFamily,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                lineHeight = 30.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = currentAct.promptId,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Interactive Input by Activity Type
                    when (currentAct.activityType) {
                        // ================= MULTIPLE CHOICE / DECISION BRANCH =================
                        "MULTIPLE_CHOICE", "DECISION_BRANCH", "LISTENING" -> {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                currentAct.options.forEach { option ->
                                    val isSelected = selectedOption == option
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = 54.dp)
                                            .clip(RoundedCornerShape(16.dp))
                                            .clickable { selectedOption = option },
                                        shape = RoundedCornerShape(16.dp),
                                        border = BorderStroke(
                                            width = if (isSelected) 1.8.dp else 1.dp,
                                            color = if (isSelected) ChampagneGold else GoldBorderSubtle
                                        ),
                                        color = if (isSelected) {
                                            if (isDark) Emerald900.copy(alpha = 0.75f) else Emerald100.copy(alpha = 0.6f)
                                        } else {
                                            MaterialTheme.colorScheme.surface
                                        }
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(16.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(24.dp)
                                                    .clip(CircleShape)
                                                    .border(
                                                        2.dp,
                                                        if (isSelected) ChampagneGold else MaterialTheme.colorScheme.onSurfaceVariant,
                                                        CircleShape
                                                    )
                                                    .background(if (isSelected) Emerald800 else Color.Transparent),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                if (isSelected) {
                                                    Icon(
                                                        imageVector = Icons.Default.Check,
                                                        contentDescription = null,
                                                        tint = ChampagneGoldLight,
                                                        modifier = Modifier.size(14.dp)
                                                    )
                                                }
                                            }

                                            Spacer(modifier = Modifier.width(12.dp))

                                            Text(
                                                text = option,
                                                fontFamily = ArabicFontFamily,
                                                fontSize = 17.sp,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // ================= SENTENCE BUILDER =================
                        "SENTENCE_BUILDER" -> {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 92.dp)
                                        .clip(RoundedCornerShape(16.dp)),
                                    shape = RoundedCornerShape(16.dp),
                                    border = BorderStroke(1.5.dp, ChampagneGold.copy(alpha = 0.75f)),
                                    color = MaterialTheme.colorScheme.surface
                                ) {
                                    if (selectedChips.isEmpty()) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(92.dp)
                                                .padding(horizontal = 16.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "Ketuk kata di bawah secara berurutan untuk menyusun kalimat di sini...",
                                                fontSize = 13.sp,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    } else {
                                        FlowRow(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(12.dp),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            selectedChips.forEachIndexed { index, chip ->
                                                Surface(
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(10.dp))
                                                        .clickable { viewModel.removeSentenceChip(index) },
                                                    shape = RoundedCornerShape(10.dp),
                                                    border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.55f)),
                                                    color = Emerald800
                                                ) {
                                                    Text(
                                                        text = "$chip ×",
                                                        fontFamily = ArabicFontFamily,
                                                        color = Color.White,
                                                        fontSize = 16.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                Text(
                                    text = "Pilihan Kata yang Tersedia:",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    currentAct.wordChips.forEach { chip ->
                                        Surface(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(12.dp))
                                                .clickable { viewModel.addSentenceChip(chip) },
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(1.dp, GoldBorderSubtle),
                                            color = MaterialTheme.colorScheme.surface
                                        ) {
                                            Text(
                                                text = chip,
                                                fontFamily = ArabicFontFamily,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Medium,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                                            )
                                        }
                                    }
                                }

                                if (selectedChips.isNotEmpty()) {
                                    TextButton(
                                        onClick = { viewModel.clearSentenceChips() },
                                        modifier = Modifier.align(Alignment.End)
                                    ) {
                                        Text("Reset Susunan", fontSize = 12.sp, color = ErrorRed)
                                    }
                                }
                            }
                        }

                        // ================= SPEAKING WITH FALLBACKS =================
                        "SPEAKING" -> {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                if (!useTypingFallback) {
                                    Box(
                                        modifier = Modifier
                                            .size(82.dp)
                                            .clip(CircleShape)
                                            .background(if (isMicListening) ErrorRed else Emerald800)
                                            .border(2.5.dp, ChampagneGold, CircleShape)
                                            .clickable {
                                                if (isMicListening) {
                                                    viewModel.speechService.stopListening()
                                                } else {
                                                    viewModel.speechService.startListening(
                                                        onResult = { spoken ->
                                                            viewModel.submitSpeech(spoken, currentAct.correctAnswer) { isAcc, eval ->
                                                                isAnswerCorrect = isAcc
                                                                feedbackMessage = if (isAcc) eval.feedbackAr else "Silakan coba lagi dengan pelafalan yang lebih jelas."
                                                                isFeedbackVisible = true
                                                            }
                                                        },
                                                        onError = { err ->
                                                            feedbackMessage = err
                                                            isFeedbackVisible = true
                                                        }
                                                    )
                                                }
                                            }
                                            .testTag("mic_button"),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = if (isMicListening) Icons.Default.MicOff else Icons.Default.Mic,
                                            contentDescription = "Mikrofon",
                                            tint = Color.White,
                                            modifier = Modifier.size(38.dp)
                                        )
                                    }

                                    Text(
                                        text = if (isMicListening) "Mendengarkan ucapan... Silakan bicara sekarang!" else "Tekan mikrofon dan ucapkan kalimat dalam bahasa Arab",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isMicListening) ErrorRed else emeraldAccent
                                    )

                                    lastSpeechResult?.let { eval ->
                                        SpeechResultCard(eval = eval)
                                    }

                                    Spacer(modifier = Modifier.height(4.dp))

                                    OutlinedButton(
                                        onClick = { useTypingFallback = true },
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, GoldBorderSubtle),
                                        modifier = Modifier.heightIn(min = 48.dp)
                                    ) {
                                        Icon(Icons.Default.Keyboard, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Ganti ke Input Ketik (Keyboard)", fontSize = 12.sp)
                                    }
                                } else {
                                    OutlinedTextField(
                                        value = typedArabicAnswer,
                                        onValueChange = { typedArabicAnswer = it },
                                        label = { Text("Ketik kalimat dalam bahasa Arab di sini") },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("arabic_typing_input"),
                                        shape = RoundedCornerShape(14.dp)
                                    )

                                    if (currentAct.wordChips.isNotEmpty()) {
                                        FlowRow(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            currentAct.wordChips.forEach { chip ->
                                                Surface(
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(10.dp))
                                                        .clickable {
                                                            typedArabicAnswer = if (typedArabicAnswer.isBlank()) chip else "$typedArabicAnswer $chip"
                                                        },
                                                    shape = RoundedCornerShape(10.dp),
                                                    border = BorderStroke(1.dp, GoldBorderSubtle),
                                                    color = MaterialTheme.colorScheme.surface
                                                ) {
                                                    Text(
                                                        text = chip,
                                                        fontFamily = ArabicFontFamily,
                                                        fontSize = 14.sp,
                                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }

                                    TextButton(
                                        onClick = { useTypingFallback = false },
                                        modifier = Modifier.heightIn(min = 48.dp)
                                    ) {
                                        Icon(Icons.Default.Mic, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Kembali ke Input Suara (Mikrofon)", fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }

                    // Progressive Hint System Card
                    HintCard(
                        currentHintLevel = hintLevel,
                        hint1 = currentAct.hint1,
                        hint2 = currentAct.hint2,
                        hint3 = currentAct.hint3,
                        onRequestHint = { viewModel.requestNextHint() }
                    )

                    // Feedback Message Banner
                    if (isFeedbackVisible && feedbackMessage != null) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(
                                1.dp,
                                if (isAnswerCorrect) SuccessGreen.copy(alpha = 0.4f) else ErrorRed.copy(alpha = 0.4f)
                            ),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isAnswerCorrect) {
                                    if (isDark) Emerald900.copy(alpha = 0.7f) else Emerald100
                                } else {
                                    if (isDark) Color(0xFF3A1219) else Color(0xFFFFE4E6)
                                }
                            )
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (isAnswerCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                                        contentDescription = null,
                                        tint = if (isAnswerCorrect) SuccessGreen else ErrorRed,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (isAnswerCorrect) "Tepat Sekali! (Jawaban Benar)" else "Belum Tepat, Silakan Coba Lagi",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = if (isAnswerCorrect) SuccessGreen else ErrorRed
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = feedbackMessage ?: "",
                                    fontSize = 13.sp,
                                    lineHeight = 18.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                if (currentAct.explanationAr.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = currentAct.explanationAr,
                                        fontFamily = ArabicFontFamily,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Action Button: Submit or Advance
                    if (!isAnswerCorrect) {
                        Button(
                            onClick = {
                                val answerToSubmit = when (currentAct.activityType) {
                                    "SENTENCE_BUILDER" -> selectedChips.joinToString(" ")
                                    "SPEAKING" -> if (useTypingFallback) typedArabicAnswer else (lastSpeechResult?.transcript ?: "")
                                    else -> selectedOption ?: ""
                                }

                                if (answerToSubmit.isBlank()) {
                                    feedbackMessage = "Silakan pilih jawaban atau rekam suara Anda terlebih dahulu."
                                    isFeedbackVisible = true
                                    return@Button
                                }

                                viewModel.submitAnswer(answerToSubmit) { isCorr, fb ->
                                    isAnswerCorrect = isCorr
                                    feedbackMessage = fb
                                    isFeedbackVisible = true
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("submit_activity_btn"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Emerald800)
                        ) {
                            Text(
                                text = "Periksa Jawaban",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    } else {
                        Button(
                            onClick = {
                                viewModel.advanceToNextActivity()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("next_activity_btn"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Gold700)
                        ) {
                            Text(
                                text = if (activityIndex + 1 < currentMission.activities.size) "Lanjut ke Aktivitas Berikutnya ▶" else "Selesaikan Misi & Ambil XP ★",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun SpeechResultCard(eval: SpeechEvaluationResult) {
    LuxuryCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 14.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "Evaluasi Pelafalan & Komunikasi:",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Pelafalan: ${eval.pronunciationScore}%", fontSize = 11.sp)
                Text(text = "Kelancaran: ${eval.fluencyScore}%", fontSize = 11.sp)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Tata Bahasa: ${eval.grammarScore}%", fontSize = 11.sp)
                Text(text = "Kosakata: ${eval.vocabularyScore}%", fontSize = 11.sp)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Nilai Keseluruhan: ${eval.overallScore}%",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = if (eval.isAcceptable) SuccessGreen else Gold700
            )
        }
    }
}
