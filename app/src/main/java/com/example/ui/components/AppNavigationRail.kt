package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.SupervisorAccount
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.SupervisorAccount
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.VoiceGenderPreference
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ChampagneGoldLight
import com.example.ui.theme.ChampagneGoldSoft
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.Gold700
import com.example.ui.theme.ObsidianJadeSurface
import com.example.ui.theme.RoyalEmeraldDeep
import com.example.ui.theme.Slate500
import com.example.viewmodel.MainViewModel
import com.example.viewmodel.ScreenState

@Composable
fun AppNavigationRail(
    viewModel: MainViewModel,
    currentScreen: ScreenState,
    isTeacher: Boolean,
    modifier: Modifier = Modifier
) {
    val voicePref by viewModel.audioService.voicePreference.collectAsState()
    val isDark = isSystemInDarkTheme()
    val railBg = if (isDark) ObsidianJadeSurface else Color(0xFFFFFEFA)

    Row(modifier = modifier.fillMaxHeight()) {
        NavigationRail(
            modifier = Modifier
                .fillMaxHeight()
                .statusBarsPadding()
                .testTag("app_navigation_rail"),
            containerColor = railBg,
            header = {
                Column(
                    modifier = Modifier.padding(vertical = 16.dp, horizontal = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Branded Gold-Rimmed Royal Emblem
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(RoyalEmeraldDeep, Emerald800)
                                )
                            )
                            .border(
                                width = 1.5.dp,
                                brush = Brush.linearGradient(
                                    colors = listOf(ChampagneGold, ChampagneGoldLight)
                                ),
                                shape = RoundedCornerShape(16.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "ع",
                            fontFamily = ArabicFontFamily,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = ChampagneGoldLight
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Arabiyyun",
                        fontFamily = DisplayFontFamily,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) ChampagneGoldLight else Emerald900,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "عَرَبِيٌّ فِي حَيَاتِي",
                        fontFamily = ArabicFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) ChampagneGold else Emerald700,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Global Voice Mode Selector Pill
                    Surface(
                        onClick = {
                            val nextPref = when (voicePref) {
                                VoiceGenderPreference.CONTEXT_AWARE -> VoiceGenderPreference.FORCE_MALE
                                VoiceGenderPreference.FORCE_MALE -> VoiceGenderPreference.FORCE_FEMALE
                                VoiceGenderPreference.FORCE_FEMALE -> VoiceGenderPreference.CONTEXT_AWARE
                            }
                            viewModel.audioService.setVoicePreference(nextPref)
                        },
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.4f)),
                        color = when (voicePref) {
                            VoiceGenderPreference.FORCE_MALE -> if (isDark) Emerald900 else Emerald100
                            VoiceGenderPreference.FORCE_FEMALE -> if (isDark) Color(0xFF4C0519) else Color(0xFFFCE7F3)
                            VoiceGenderPreference.CONTEXT_AWARE -> if (isDark) Gold700.copy(alpha = 0.3f) else ChampagneGoldSoft
                        },
                        modifier = Modifier.padding(horizontal = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "${voicePref.icon} ${voicePref.labelId}",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = when (voicePref) {
                                    VoiceGenderPreference.FORCE_FEMALE -> if (isDark) Color(0xFFFBCFE8) else Color(0xFF9D174D)
                                    VoiceGenderPreference.FORCE_MALE -> if (isDark) Emerald100 else Emerald900
                                    VoiceGenderPreference.CONTEXT_AWARE -> if (isDark) ChampagneGoldLight else Gold700
                                },
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Klik ubah suara",
                                fontSize = 8.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        ) {
            val itemColors = NavigationRailItemDefaults.colors(
                selectedIconColor = if (isDark) ChampagneGoldLight else Emerald900,
                selectedTextColor = if (isDark) ChampagneGoldLight else Emerald900,
                unselectedIconColor = if (isDark) Color(0xFF9DB5AC) else Slate500,
                unselectedTextColor = if (isDark) Color(0xFF9DB5AC) else Slate500,
                indicatorColor = if (isDark) Emerald800 else Emerald100
            )

            val goldItemColors = NavigationRailItemDefaults.colors(
                selectedIconColor = if (isDark) ChampagneGoldLight else Gold700,
                selectedTextColor = if (isDark) ChampagneGoldLight else Gold700,
                unselectedIconColor = if (isDark) Color(0xFF9DB5AC) else Slate500,
                unselectedTextColor = if (isDark) Color(0xFF9DB5AC) else Slate500,
                indicatorColor = if (isDark) Gold700.copy(alpha = 0.4f) else ChampagneGoldSoft
            )

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val isDashboard = currentScreen == ScreenState.DASHBOARD
                    NavigationRailItem(
                        selected = isDashboard,
                        onClick = { viewModel.navigateTo(ScreenState.DASHBOARD) },
                        icon = {
                            Icon(
                                if (isDashboard) Icons.Filled.Home else Icons.Outlined.Home,
                                contentDescription = "Beranda",
                                modifier = Modifier.size(23.dp)
                            )
                        },
                        label = {
                            Text(
                                "Beranda",
                                fontSize = 11.sp,
                                fontWeight = if (isDashboard) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = itemColors
                    )

                    val isWorld = currentScreen == ScreenState.WORLD_MAP
                    NavigationRailItem(
                        selected = isWorld,
                        onClick = { viewModel.navigateTo(ScreenState.WORLD_MAP) },
                        icon = {
                            Icon(
                                if (isWorld) Icons.Filled.Public else Icons.Outlined.Public,
                                contentDescription = "Peta Dunia",
                                modifier = Modifier.size(23.dp)
                            )
                        },
                        label = {
                            Text(
                                "Peta Dunia",
                                fontSize = 11.sp,
                                fontWeight = if (isWorld) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = itemColors
                    )

                    val isVocab = currentScreen == ScreenState.VOCABULARY
                    NavigationRailItem(
                        selected = isVocab,
                        onClick = { viewModel.navigateTo(ScreenState.VOCABULARY) },
                        icon = {
                            Icon(
                                if (isVocab) Icons.Filled.MenuBook else Icons.Outlined.MenuBook,
                                contentDescription = "Kamus Kosakata",
                                modifier = Modifier.size(23.dp)
                            )
                        },
                        label = {
                            Text(
                                "Kamus",
                                fontSize = 11.sp,
                                fontWeight = if (isVocab) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = itemColors
                    )

                    val isAchieve = currentScreen == ScreenState.ACHIEVEMENTS
                    NavigationRailItem(
                        selected = isAchieve,
                        onClick = { viewModel.navigateTo(ScreenState.ACHIEVEMENTS) },
                        icon = {
                            Icon(
                                if (isAchieve) Icons.Filled.EmojiEvents else Icons.Outlined.EmojiEvents,
                                contentDescription = "Prestasi",
                                modifier = Modifier.size(23.dp)
                            )
                        },
                        label = {
                            Text(
                                "Prestasi",
                                fontSize = 11.sp,
                                fontWeight = if (isAchieve) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = goldItemColors
                    )

                    if (isTeacher) {
                        val isTeacherScreen = currentScreen == ScreenState.TEACHER_DASHBOARD
                        NavigationRailItem(
                            selected = isTeacherScreen,
                            onClick = { viewModel.navigateTo(ScreenState.TEACHER_DASHBOARD) },
                            icon = {
                                Icon(
                                    if (isTeacherScreen) Icons.Filled.SupervisorAccount else Icons.Outlined.SupervisorAccount,
                                    contentDescription = "Panel Guru",
                                    modifier = Modifier.size(23.dp)
                                )
                            },
                            label = {
                                Text(
                                    "Guru",
                                    fontSize = 11.sp,
                                    fontWeight = if (isTeacherScreen) FontWeight.Bold else FontWeight.Medium
                                )
                            },
                            colors = itemColors
                        )
                    }

                    val isProfile = currentScreen == ScreenState.PROFILE
                    NavigationRailItem(
                        selected = isProfile,
                        onClick = { viewModel.navigateTo(ScreenState.PROFILE) },
                        icon = {
                            Icon(
                                if (isProfile) Icons.Filled.Person else Icons.Outlined.Person,
                                contentDescription = "Profil Pengguna",
                                modifier = Modifier.size(23.dp)
                            )
                        },
                        label = {
                            Text(
                                "Profil",
                                fontSize = 11.sp,
                                fontWeight = if (isProfile) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = itemColors
                    )
                }

                // Quick Audio Preview Action at bottom of Rail
                Column(
                    modifier = Modifier.padding(bottom = 18.dp, top = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        onClick = {
                            val testPhrase = "مَرْحَباً بِكَ فِي بَرْنَامَجِ مُحَاكَاةِ الحَيَاةِ العَرَبِيَّةِ!"
                            viewModel.audioService.speak(testPhrase, "teacher_female_01")
                        },
                        shape = CircleShape,
                        color = if (isDark) Emerald900 else Emerald100,
                        border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.5f)),
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.VolumeUp,
                                contentDescription = "Uji Suara Bahasa Arab",
                                tint = if (isDark) ChampagneGoldLight else Emerald900,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Tes Suara",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Subtle Gold Vertical Hairline Separator
        Box(
            modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            ChampagneGold.copy(alpha = 0.1f),
                            ChampagneGold.copy(alpha = 0.45f),
                            ChampagneGold.copy(alpha = 0.1f)
                        )
                    )
                )
        )
    }
}
