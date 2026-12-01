package com.example.ui.screens.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.AudioService
import com.example.audio.VoiceGenderPreference
import com.example.data.seed.SeedFinalChallenge
import com.example.ui.components.FluencyProgressDashboard
import com.example.ui.components.LuxuryCard
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ChampagneGoldLight
import com.example.ui.theme.ChampagneGoldSoft
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.Gold100
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold500
import com.example.ui.theme.Gold600
import com.example.ui.theme.Gold700
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.RoyalEmeraldDeep
import com.example.ui.theme.WarningOrange
import com.example.viewmodel.MainViewModel
import com.example.viewmodel.ScreenState

@Composable
fun StudentDashboardScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val user by viewModel.currentUser.collectAsState()
    val profile by viewModel.currentProfile.collectAsState()
    val completedIds by viewModel.completedMissionIds.collectAsState()
    val vocabList by viewModel.vocabularyList.collectAsState()
    val allMissions = viewModel.repository.allMissions

    // Determine Next Recommended Mission
    val nextMission = allMissions.find { !completedIds.contains(it.id) } ?: allMissions.first()
    val masteredVocab = vocabList.count { it.mastery >= 70 }
    val overallFluency = profile?.speakingMastery?.coerceAtLeast(65) ?: 75

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .testTag("student_dashboard_screen")
    ) {
        val isLaptopLayout = maxWidth >= 720.dp

        if (isLaptopLayout) {
            // Laptop / Large Screen: Dual Column Dashboard Layout
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Left Column: User Profile, Voice Studio & Progress Charts
                Column(
                    modifier = Modifier
                        .width(380.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    WelcomeHeader(userName = user?.name, avatar = profile?.avatar) {
                        viewModel.navigateTo(ScreenState.PROFILE)
                    }

                    StatsBanner(
                        streak = profile?.streak ?: 1,
                        xp = profile?.xp ?: 0,
                        level = profile?.currentLevel ?: 1
                    )

                    FluencyProgressDashboard(
                        overallFluencyScore = overallFluency,
                        completedScenariosCount = completedIds.size,
                        totalScenariosCount = allMissions.size,
                        masteredVocabCount = masteredVocab,
                        totalVocabCount = vocabList.size
                    )

                    ArabicVoiceStudioCard(audioService = viewModel.audioService)

                    SkillsCard(
                        listening = profile?.listeningMastery ?: 70,
                        speaking = profile?.speakingMastery ?: 60,
                        reading = profile?.readingMastery ?: 80,
                        writing = profile?.writingMastery ?: 65,
                        vocabulary = profile?.vocabularyMastery ?: 75,
                        grammar = profile?.grammarMastery ?: 68
                    )
                }

                // Right Column: Recommended Mission & Quick Actions & Final Challenge
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    NextMissionHeroCard(
                        titleAr = nextMission.titleAr,
                        objective = nextMission.objective,
                        xp = nextMission.xp,
                        onContinue = { viewModel.startMission(nextMission) }
                    )

                    QuickActionsSection(viewModel = viewModel)

                    FinalChallengeBanner {
                        viewModel.startMission(SeedFinalChallenge.finalChallengeMission)
                    }
                }
            }
        } else {
            // Handphone / Compact Layout: Single Scrollable Column
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                WelcomeHeader(userName = user?.name, avatar = profile?.avatar) {
                    viewModel.navigateTo(ScreenState.PROFILE)
                }

                StatsBanner(
                    streak = profile?.streak ?: 1,
                    xp = profile?.xp ?: 0,
                    level = profile?.currentLevel ?: 1
                )

                NextMissionHeroCard(
                    titleAr = nextMission.titleAr,
                    objective = nextMission.objective,
                    xp = nextMission.xp,
                    onContinue = { viewModel.startMission(nextMission) }
                )

                FluencyProgressDashboard(
                    overallFluencyScore = overallFluency,
                    completedScenariosCount = completedIds.size,
                    totalScenariosCount = allMissions.size,
                    masteredVocabCount = masteredVocab,
                    totalVocabCount = vocabList.size
                )

                ArabicVoiceStudioCard(audioService = viewModel.audioService)

                QuickActionsSection(viewModel = viewModel)

                FinalChallengeBanner {
                    viewModel.startMission(SeedFinalChallenge.finalChallengeMission)
                }

                SkillsCard(
                    listening = profile?.listeningMastery ?: 70,
                    speaking = profile?.speakingMastery ?: 60,
                    reading = profile?.readingMastery ?: 80,
                    writing = profile?.writingMastery ?: 65,
                    vocabulary = profile?.vocabularyMastery ?: 75,
                    grammar = profile?.grammarMastery ?: 68
                )

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun WelcomeHeader(
    userName: String?,
    avatar: String?,
    onProfileClick: () -> Unit
) {
    val isDark = isSystemInDarkTheme()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Ahlan wa Sahlan,",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (isDark) ChampagneGold else Gold700,
                letterSpacing = 0.6.sp
            )
            Text(
                text = userName ?: "Pelajar Pintar",
                fontFamily = DisplayFontFamily,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(3.dp))
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (isDark) Emerald900.copy(alpha = 0.65f) else Emerald100.copy(alpha = 0.7f),
                border = BorderStroke(0.8.dp, ChampagneGold.copy(alpha = 0.35f))
            ) {
                Text(
                    text = "عِشِ المَوْقِفَ، تَكَلَّمْ بِالعَرَبِيَّةِ • Simulasi Nyata",
                    fontFamily = ArabicFontFamily,
                    fontSize = 12.sp,
                    color = if (isDark) ChampagneGoldLight else Emerald900,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = listOf(RoyalEmeraldDeep, Emerald800)
                    )
                )
                .border(
                    width = 2.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(ChampagneGold, ChampagneGoldLight)
                    ),
                    shape = CircleShape
                )
                .clickable { onProfileClick() },
            contentAlignment = Alignment.Center
        ) {
            Text(text = avatar ?: "🧑‍🎓", fontSize = 24.sp)
        }
    }
}

@Composable
private fun StatsBanner(
    streak: Int,
    xp: Int,
    level: Int
) {
    val isDark = isSystemInDarkTheme()

    LuxuryCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 20.dp,
        elevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Streak
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(WarningOrange.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = null,
                            tint = WarningOrange,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "$streak",
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp,
                        color = WarningOrange
                    )
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "Hari Beruntun",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(32.dp)
                    .background(GoldBorderSubtle)
            )

            // XP
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(ChampagneGold.copy(alpha = 0.18f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.ElectricBolt,
                            contentDescription = null,
                            tint = if (isDark) ChampagneGoldLight else Gold700,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "$xp",
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp,
                        color = if (isDark) ChampagneGoldLight else Gold700
                    )
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "Poin XP",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(32.dp)
                    .background(GoldBorderSubtle)
            )

            // Level
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(Emerald700.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (isDark) Emerald100 else Emerald700,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Lv. $level",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = if (isDark) Emerald100 else Emerald800
                    )
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "Kehidupan Harian",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun ArabicVoiceStudioCard(
    audioService: AudioService,
    modifier: Modifier = Modifier
) {
    val voicePref by audioService.voicePreference.collectAsState()
    val isDark = isSystemInDarkTheme()

    LuxuryCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 20.dp,
        elevation = 3.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(if (isDark) Emerald900 else Emerald100)
                            .border(1.dp, ChampagneGold.copy(alpha = 0.45f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "🎙️", fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Studio Suara & Pelafalan Arab",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = if (isDark) ChampagneGoldLight else Emerald900
                        )
                        Text(
                            text = "Ganti vokal sesuai konteks (Pria / Wanita)",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = when (voicePref) {
                        VoiceGenderPreference.FORCE_MALE -> if (isDark) Emerald900 else Emerald100
                        VoiceGenderPreference.FORCE_FEMALE -> if (isDark) Color(0xFF4C0519) else Color(0xFFFCE7F3)
                        VoiceGenderPreference.CONTEXT_AWARE -> if (isDark) Gold700.copy(alpha = 0.35f) else ChampagneGoldSoft
                    },
                    border = BorderStroke(0.8.dp, ChampagneGold.copy(alpha = 0.35f))
                ) {
                    Text(
                        text = voicePref.icon,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Three Selection Chips for Voice
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val options = listOf(
                    Triple(VoiceGenderPreference.CONTEXT_AWARE, "Otomatis Konteks", "🎭"),
                    Triple(VoiceGenderPreference.FORCE_MALE, "Pria (Fahad)", "🧔"),
                    Triple(VoiceGenderPreference.FORCE_FEMALE, "Wanita (Maryam)", "🧕")
                )
                options.forEach { (pref, label, icon) ->
                    val isSelected = voicePref == pref
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { audioService.setVoicePreference(pref) },
                        border = if (isSelected) BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.6f)) else null,
                        color = if (isSelected) {
                            if (pref == VoiceGenderPreference.FORCE_FEMALE) Color(0xFFBE185D) else Emerald800
                        } else MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(text = icon, fontSize = 13.sp)
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = label,
                                fontSize = 10.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Test phrase buttons with authentic Arabic articulation
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    onClick = {
                        audioService.speakAsMale("السَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللهِ، أَهْلًا وَسَهْلًا بِكَ!")
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = if (isDark) Emerald900 else Emerald100,
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(text = "🧔", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Tes Suara Pria",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isDark) Emerald100 else Emerald900
                        )
                    }
                }

                Surface(
                    onClick = {
                        audioService.speakAsFemale("السَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللهِ، أَهْلًا وَسَهْلًا بِكِ!")
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = if (isDark) Color(0xFF500724) else Color(0xFFFCE7F3),
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(text = "🧕", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Tes Suara Wanita",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isDark) Color(0xFFFBCFE8) else Color(0xFF9D174D)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun NextMissionHeroCard(
    titleAr: String,
    objective: String,
    xp: Int,
    onContinue: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("next_mission_card"),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.2.dp, ChampagneGold.copy(alpha = 0.65f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Luxury Palace Banner Background Image
            Image(
                painter = painterResource(id = R.drawable.img_hero_palace_banner),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )

            // Rich Royal Emerald Gradient Scrim for crystal-clear typography contrast
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                RoyalEmeraldDeep.copy(alpha = 0.94f),
                                Emerald900.copy(alpha = 0.85f),
                                RoyalEmeraldDeep.copy(alpha = 0.72f)
                            )
                        )
                    )
            )

            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = ChampagneGold.copy(alpha = 0.22f),
                        border = BorderStroke(0.8.dp, ChampagneGold.copy(alpha = 0.6f)),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "✦ Misi Simulasi Berikutnya",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = ChampagneGoldLight,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Surface(
                        color = RoyalEmeraldDeep.copy(alpha = 0.7f),
                        border = BorderStroke(0.8.dp, Gold400.copy(alpha = 0.6f)),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "+$xp XP",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = ChampagneGoldLight,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = titleAr,
                    fontFamily = ArabicFontFamily,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = objective,
                    fontSize = 13.sp,
                    color = Emerald50.copy(alpha = 0.92f),
                    lineHeight = 19.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = { onContinue() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("continue_mission_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ChampagneGold,
                        contentColor = RoyalEmeraldDeep
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = RoyalEmeraldDeep
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Lanjutkan Misi Sekarang",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = RoyalEmeraldDeep
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickActionsSection(viewModel: MainViewModel) {
    val isDark = isSystemInDarkTheme()

    Column {
        Text(
            text = "Pusat Pembelajaran & Eksplorasi",
            fontFamily = DisplayFontFamily,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // World Map Menu Card
            LuxuryCard(
                modifier = Modifier
                    .weight(1f)
                    .clickable { viewModel.navigateTo(ScreenState.WORLD_MAP) }
                    .testTag("open_world_map_btn"),
                cornerRadius = 18.dp,
                elevation = 3.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(RoyalEmeraldDeep, Emerald700)
                                )
                            )
                            .border(1.dp, ChampagneGold.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Public,
                            contentDescription = null,
                            tint = ChampagneGoldLight,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Peta Dunia Arab",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "21 Lokasi Kehidupan",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // AI Roleplay Menu Card
            LuxuryCard(
                modifier = Modifier
                    .weight(1f)
                    .clickable { viewModel.startRoleplay(viewModel.roleplayEngine.scenarios.first()) }
                    .testTag("open_roleplay_btn"),
                cornerRadius = 18.dp,
                elevation = 3.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(Gold700, Gold500)
                                )
                            )
                            .border(1.dp, ChampagneGoldLight.copy(alpha = 0.7f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.RecordVoiceOver,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Simulasi Interaktif",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Dialog Langsung AI",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Firebase AI Scenario Generator Menu Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { viewModel.navigateTo(ScreenState.AI_SCENARIO_GENERATOR) }
                .testTag("open_ai_generator_btn"),
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.45f)),
            colors = CardDefaults.cardColors(
                containerColor = if (isDark) Emerald900.copy(alpha = 0.55f) else Emerald100.copy(alpha = 0.65f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(RoyalEmeraldDeep)
                            .border(1.dp, ChampagneGold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = ChampagneGoldLight,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Generator Skenario AI",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = if (isDark) ChampagneGoldLight else RoyalEmeraldDeep
                        )
                        Text(
                            text = "Buat simulasi kehidupan kustom dengan suara otentik",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = if (isDark) ChampagneGoldLight else Emerald800
                )
            }
        }
    }
}

@Composable
private fun FinalChallengeBanner(onOpen: () -> Unit) {
    val isDark = isSystemInDarkTheme()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpen() }
            .testTag("open_final_challenge_btn"),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.2.dp, ChampagneGold.copy(alpha = 0.65f)),
        colors = CardDefaults.cardColors(
            containerColor = if (isDark) Color(0xFF2B210B) else ChampagneGoldSoft
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Gold700, ChampagneGold)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.WorkspacePremium,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Tantangan Utama: Sehari Penuh Bahasa Arab",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = if (isDark) ChampagneGoldLight else Gold700
                    )
                    Text(
                        text = "Simulasi lengkap menguji respons situasi darurat",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null,
                tint = if (isDark) ChampagneGoldLight else Gold700
            )
        }
    }
}

@Composable
private fun SkillsCard(
    listening: Int,
    speaking: Int,
    reading: Int,
    writing: Int,
    vocabulary: Int,
    grammar: Int
) {
    Column {
        Text(
            text = "6 Keterampilan Bahasa (Al-Mahārāt Al-Lughawiyyah)",
            fontFamily = DisplayFontFamily,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(10.dp))

        LuxuryCard(
            modifier = Modifier.fillMaxWidth(),
            cornerRadius = 18.dp,
            elevation = 3.dp
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                SkillProgressRow(title = "Menyimak (Istima' - Listening)", score = listening, color = Emerald800)
                Spacer(modifier = Modifier.height(10.dp))
                SkillProgressRow(title = "Berbicara (Kalam - Speaking)", score = speaking, color = Gold600)
                Spacer(modifier = Modifier.height(10.dp))
                SkillProgressRow(title = "Membaca (Qira'ah - Reading)", score = reading, color = Emerald700)
                Spacer(modifier = Modifier.height(10.dp))
                SkillProgressRow(title = "Menulis (Kitabah - Writing)", score = writing, color = Color(0xFF0284C7))
                Spacer(modifier = Modifier.height(10.dp))
                SkillProgressRow(title = "Kosakata (Mufradat - Vocabulary)", score = vocabulary, color = Color(0xFF8B5CF6))
                Spacer(modifier = Modifier.height(10.dp))
                SkillProgressRow(title = "Tata Bahasa (Qawa'id - Grammar)", score = grammar, color = Color(0xFFEC4899))
            }
        }
    }
}

@Composable
fun SkillProgressRow(title: String, score: Int, color: Color) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = title, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            Text(text = "$score%", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = color)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { (score / 100f).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = color,
            trackColor = color.copy(alpha = 0.2f)
        )
    }
}
