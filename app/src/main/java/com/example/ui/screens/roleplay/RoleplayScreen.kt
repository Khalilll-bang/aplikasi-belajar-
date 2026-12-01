package com.example.ui.screens.roleplay

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.LuxuryCard
import com.example.ui.components.PremiumAppBackground
import com.example.ui.components.PremiumHeaderBanner
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ChampagneGoldLight
import com.example.ui.theme.ChampagneGoldSoft
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold700
import com.example.ui.theme.GoldBorderSubtle
import com.example.viewmodel.MainViewModel
import com.example.viewmodel.ScreenState

@Composable
fun RoleplayScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val scenario by viewModel.activeScenario.collectAsState()
    val chatHistory by viewModel.roleplayChatHistory.collectAsState()

    var inputMessage by remember { mutableStateOf("") }

    val isDark = isSystemInDarkTheme()
    val emeraldAccent = if (isDark) Emerald200 else Emerald800
    val goldAccent = if (isDark) Gold400 else Gold700

    BackHandler {
        viewModel.navigateTo(ScreenState.DASHBOARD)
    }

    PremiumAppBackground(modifier = modifier) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .testTag("roleplay_screen")
        ) {
            val isLaptopLayout = maxWidth >= 720.dp

            Column(modifier = Modifier.fillMaxSize()) {
                // Luxury Top App Bar
                PremiumHeaderBanner(applyStatusBarsPadding = true) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { viewModel.navigateTo(ScreenState.DASHBOARD) },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Kembali",
                                tint = Color.White
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        colors = listOf(ChampagneGoldSoft, Emerald100)
                                    )
                                )
                                .border(1.5.dp, ChampagneGold, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "🎭", fontSize = 20.sp)
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Text(
                                text = scenario.characterNameAr,
                                fontFamily = ArabicFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color.White
                            )
                            Text(
                                text = "${scenario.characterRoleAr} • ${scenario.locationNameAr}",
                                fontSize = 11.sp,
                                color = ChampagneGoldLight
                            )
                        }
                    }
                }

                if (isLaptopLayout) {
                    // Laptop Layout: 2-Column Split
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .navigationBarsPadding()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Left Column: Character Dossier & Voice Studio
                        LuxuryCard(
                            modifier = Modifier
                                .width(340.dp)
                                .fillMaxHeight(),
                            cornerRadius = 20.dp,
                            borderColor = ChampagneGold.copy(alpha = 0.45f)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(18.dp)
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clip(CircleShape)
                                            .background(Emerald100)
                                            .border(1.5.dp, ChampagneGold, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(text = "🧑‍💼", fontSize = 26.sp)
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = scenario.characterNameAr,
                                            fontFamily = ArabicFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 19.sp,
                                            color = emeraldAccent
                                        )
                                        Text(
                                            text = scenario.characterRoleAr,
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                HorizontalDivider(color = GoldBorderSubtle)

                                Text(
                                    text = "Lokasi: ${scenario.locationNameAr}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Text(
                                    text = scenario.promptContext,
                                    fontSize = 12.sp,
                                    lineHeight = 18.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Text(
                                    text = "Target Simulasi: ${scenario.targetGoals.joinToString(" • ")}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = goldAccent
                                )

                                HorizontalDivider(color = GoldBorderSubtle)

                                Text(
                                    text = "Uji Karakter Suara:",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = emeraldAccent
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Surface(
                                        onClick = { viewModel.audioService.speakAsMale(scenario.initialAiGreetingAr) },
                                        shape = RoundedCornerShape(10.dp),
                                        color = Emerald100,
                                        border = BorderStroke(1.dp, GoldBorderSubtle),
                                        modifier = Modifier
                                            .weight(1f)
                                            .heightIn(min = 48.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Text(text = "🧔", fontSize = 14.sp)
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(text = "Suara Pria", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Emerald800)
                                        }
                                    }

                                    Surface(
                                        onClick = { viewModel.audioService.speakAsFemale(scenario.initialAiGreetingAr) },
                                        shape = RoundedCornerShape(10.dp),
                                        color = Color(0xFFFCE7F3),
                                        border = BorderStroke(1.dp, GoldBorderSubtle),
                                        modifier = Modifier
                                            .weight(1f)
                                            .heightIn(min = 48.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Text(text = "🧕", fontSize = 14.sp)
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(text = "Suara Wanita", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF9D174D))
                                        }
                                    }
                                }

                                HorizontalDivider(color = GoldBorderSubtle)

                                Text(
                                    text = "Pilih Skenario Percakapan:",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                viewModel.roleplayEngine.scenarios.forEach { sc ->
                                    val isSelected = sc.scenarioId == scenario.scenarioId
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = 48.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { viewModel.startRoleplay(sc) },
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, if (isSelected) ChampagneGold else GoldBorderSubtle),
                                        color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.surfaceVariant
                                    ) {
                                        Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                                            Text(
                                                text = "${sc.characterNameAr} (${sc.locationNameAr})",
                                                fontFamily = ArabicFontFamily,
                                                fontSize = 14.sp,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Right Column: Chat messages & Response Composer
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        ) {
                            ChatMessagesList(
                                chatHistory = chatHistory,
                                viewModel = viewModel,
                                modifier = Modifier.weight(1f)
                            )

                            QuickSuggestionsRow(
                                scenarioId = scenario.scenarioId,
                                onSelect = { inputMessage = it }
                            )

                            ChatInputBar(
                                inputMessage = inputMessage,
                                onMessageChange = { inputMessage = it },
                                applyNavigationBarsPadding = false,
                                onSend = {
                                    if (inputMessage.isNotBlank()) {
                                        viewModel.sendRoleplayMessage(inputMessage)
                                        inputMessage = ""
                                    }
                                }
                            )
                        }
                    }
                } else {
                    // Mobile Layout: Single Column
                    Column(modifier = Modifier.fillMaxSize()) {
                        Surface(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column {
                                LazyRow(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(viewModel.roleplayEngine.scenarios) { sc ->
                                        val isSelected = sc.scenarioId == scenario.scenarioId
                                        Surface(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(12.dp))
                                                .clickable { viewModel.startRoleplay(sc) },
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(
                                                1.dp,
                                                if (isSelected) ChampagneGold else GoldBorderSubtle
                                            ),
                                            color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.surfaceVariant
                                        ) {
                                            Text(
                                                text = "${sc.characterNameAr} (${sc.locationNameAr})",
                                                fontFamily = ArabicFontFamily,
                                                fontSize = 13.sp,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                            )
                                        }
                                    }
                                }
                                HorizontalDivider(color = GoldBorderSubtle)
                            }
                        }

                        ChatMessagesList(
                            chatHistory = chatHistory,
                            viewModel = viewModel,
                            modifier = Modifier.weight(1f)
                        )

                        QuickSuggestionsRow(
                            scenarioId = scenario.scenarioId,
                            onSelect = { inputMessage = it }
                        )

                        ChatInputBar(
                            inputMessage = inputMessage,
                            onMessageChange = { inputMessage = it },
                            applyNavigationBarsPadding = true,
                            onSend = {
                                if (inputMessage.isNotBlank()) {
                                    viewModel.sendRoleplayMessage(inputMessage)
                                    inputMessage = ""
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatMessagesList(
    chatHistory: List<com.example.ai.RoleplayTurn>,
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val goldAccent = if (isDark) Gold400 else Gold700

    LazyColumn(
        modifier = modifier.padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(chatHistory) { msg ->
            val isAi = msg.speakerRole == "AI"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = if (isAi) Arrangement.Start else Arrangement.End
            ) {
                Card(
                    shape = RoundedCornerShape(
                        topStart = 18.dp,
                        topEnd = 18.dp,
                        bottomStart = if (isAi) 4.dp else 18.dp,
                        bottomEnd = if (isAi) 18.dp else 4.dp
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
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = msg.speakerNameAr,
                                fontFamily = ArabicFontFamily,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isAi) goldAccent else ChampagneGoldLight
                            )

                            if (isAi) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        onClick = { viewModel.audioService.speakAsMale(msg.textAr) },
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
                                        onClick = { viewModel.audioService.speakAsFemale(msg.textAr) },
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
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = msg.textAr,
                            fontFamily = ArabicFontFamily,
                            fontSize = 18.sp,
                            lineHeight = 28.sp,
                            color = if (isAi) MaterialTheme.colorScheme.onSurface else Color.White
                        )

                        if (msg.textId.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = msg.textId,
                                fontSize = 11.sp,
                                color = if (isAi) MaterialTheme.colorScheme.onSurfaceVariant else ChampagneGoldLight.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickSuggestionsRow(
    scenarioId: String,
    onSelect: (String) -> Unit
) {
    val suggestions = when (scenarioId) {
        "rp_restaurant" -> listOf("أُرِيدُ الأَرُزَّ وَالدَّجَاجَ", "أُرِيدُ المَاءَ مِنْ فَضْلِكَ", "الحِسَابُ مِنْ فَضْلِكَ")
        "rp_taxi" -> listOf("إِلَى الجَامِعَةِ مِنْ فَضْلِكَ", "كَمِ الأُجْرَةُ؟", "شُكْرًا لَكَ")
        "rp_doctor" -> listOf("أَشْعُرُ بِالصُّدَاعِ", "مُنْذُ يَوْمَيْنِ", "شُكْرًا يَا دُكْتُورَةُ")
        else -> listOf("أَنَا بِخَيْرٍ الحَمْدُ لِلَّهِ", "نَعَمْ، فِكْرَةٌ رَائِعَةٌ", "مَا رَأْيُكَ فِي قَهْوَةٍ؟")
    }

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(suggestions) { phrase ->
            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onSelect(phrase) },
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, GoldBorderSubtle),
                color = MaterialTheme.colorScheme.surface
            ) {
                Text(
                    text = phrase,
                    fontFamily = ArabicFontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun ChatInputBar(
    inputMessage: String,
    onMessageChange: (String) -> Unit,
    applyNavigationBarsPadding: Boolean,
    onSend: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        tonalElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            HorizontalDivider(color = ChampagneGold.copy(alpha = 0.45f))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(if (applyNavigationBarsPadding) Modifier.navigationBarsPadding() else Modifier)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputMessage,
                    onValueChange = onMessageChange,
                    placeholder = { Text("Ketik balasan bahasa Arab di sini...") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("roleplay_text_input"),
                    shape = RoundedCornerShape(16.dp),
                    maxLines = 3
                )

                Spacer(modifier = Modifier.width(8.dp))

                IconButton(
                    onClick = onSend,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Emerald800)
                        .border(1.5.dp, ChampagneGold, CircleShape)
                        .testTag("send_roleplay_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Kirim",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}
