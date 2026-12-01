package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.SupervisorAccount
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.SupervisorAccount
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ChampagneGoldLight
import com.example.ui.theme.ChampagneGoldSoft
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.Gold700
import com.example.ui.theme.ObsidianJadeSurface
import com.example.ui.theme.Slate500
import com.example.viewmodel.MainViewModel
import com.example.viewmodel.ScreenState

@Composable
fun AppBottomNavigation(
    viewModel: MainViewModel,
    currentScreen: ScreenState,
    isTeacher: Boolean,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val barBg = if (isDark) ObsidianJadeSurface else Color(0xFFFFFEFA)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
            .testTag("bottom_nav_bar"),
        color = barBg,
        tonalElevation = 8.dp,
        shadowElevation = 12.dp
    ) {
        Column {
            // Champagne Gold hairline top border
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.2.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                ChampagneGold.copy(alpha = 0.15f),
                                ChampagneGold.copy(alpha = 0.75f),
                                ChampagneGold.copy(alpha = 0.15f)
                            )
                        )
                    )
            )

            NavigationBar(
                modifier = Modifier.navigationBarsPadding(),
                containerColor = Color.Transparent,
                tonalElevation = 0.dp
            ) {
                val itemColors = NavigationBarItemDefaults.colors(
                    selectedIconColor = if (isDark) ChampagneGoldLight else Emerald900,
                    selectedTextColor = if (isDark) ChampagneGoldLight else Emerald900,
                    unselectedIconColor = if (isDark) Color(0xFF9DB5AC) else Slate500,
                    unselectedTextColor = if (isDark) Color(0xFF9DB5AC) else Slate500,
                    indicatorColor = if (isDark) Emerald800 else Emerald100
                )

                val goldItemColors = NavigationBarItemDefaults.colors(
                    selectedIconColor = if (isDark) ChampagneGoldLight else Gold700,
                    selectedTextColor = if (isDark) ChampagneGoldLight else Gold700,
                    unselectedIconColor = if (isDark) Color(0xFF9DB5AC) else Slate500,
                    unselectedTextColor = if (isDark) Color(0xFF9DB5AC) else Slate500,
                    indicatorColor = if (isDark) Gold700.copy(alpha = 0.4f) else ChampagneGoldSoft
                )

                // Beranda
                val isDashboard = currentScreen == ScreenState.DASHBOARD
                NavigationBarItem(
                    selected = isDashboard,
                    onClick = { viewModel.navigateTo(ScreenState.DASHBOARD) },
                    icon = {
                        Icon(
                            imageVector = if (isDashboard) Icons.Filled.Home else Icons.Outlined.Home,
                            contentDescription = "Beranda",
                            modifier = Modifier.size(22.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Beranda",
                            fontSize = 11.sp,
                            fontWeight = if (isDashboard) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = itemColors
                )

                // Peta Dunia
                val isWorld = currentScreen == ScreenState.WORLD_MAP
                NavigationBarItem(
                    selected = isWorld,
                    onClick = { viewModel.navigateTo(ScreenState.WORLD_MAP) },
                    icon = {
                        Icon(
                            imageVector = if (isWorld) Icons.Filled.Public else Icons.Outlined.Public,
                            contentDescription = "Peta Dunia",
                            modifier = Modifier.size(22.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Peta",
                            fontSize = 11.sp,
                            fontWeight = if (isWorld) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = itemColors
                )

                // Kamus
                val isVocab = currentScreen == ScreenState.VOCABULARY
                NavigationBarItem(
                    selected = isVocab,
                    onClick = { viewModel.navigateTo(ScreenState.VOCABULARY) },
                    icon = {
                        Icon(
                            imageVector = if (isVocab) Icons.Filled.MenuBook else Icons.Outlined.MenuBook,
                            contentDescription = "Kamus Kosakata",
                            modifier = Modifier.size(22.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Kamus",
                            fontSize = 11.sp,
                            fontWeight = if (isVocab) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = itemColors
                )

                // Prestasi
                val isAchieve = currentScreen == ScreenState.ACHIEVEMENTS
                NavigationBarItem(
                    selected = isAchieve,
                    onClick = { viewModel.navigateTo(ScreenState.ACHIEVEMENTS) },
                    icon = {
                        Icon(
                            imageVector = if (isAchieve) Icons.Filled.EmojiEvents else Icons.Outlined.EmojiEvents,
                            contentDescription = "Prestasi",
                            modifier = Modifier.size(22.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Prestasi",
                            fontSize = 11.sp,
                            fontWeight = if (isAchieve) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = goldItemColors
                )

                if (isTeacher) {
                    val isTeacherScreen = currentScreen == ScreenState.TEACHER_DASHBOARD
                    NavigationBarItem(
                        selected = isTeacherScreen,
                        onClick = { viewModel.navigateTo(ScreenState.TEACHER_DASHBOARD) },
                        icon = {
                            Icon(
                                imageVector = if (isTeacherScreen) Icons.Filled.SupervisorAccount else Icons.Outlined.SupervisorAccount,
                                contentDescription = "Panel Guru",
                                modifier = Modifier.size(22.dp)
                            )
                        },
                        label = {
                            Text(
                                text = "Guru",
                                fontSize = 11.sp,
                                fontWeight = if (isTeacherScreen) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = itemColors
                    )
                }

                // Profil
                val isProfile = currentScreen == ScreenState.PROFILE
                NavigationBarItem(
                    selected = isProfile,
                    onClick = { viewModel.navigateTo(ScreenState.PROFILE) },
                    icon = {
                        Icon(
                            imageVector = if (isProfile) Icons.Filled.Person else Icons.Outlined.Person,
                            contentDescription = "Profil Pengguna",
                            modifier = Modifier.size(22.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Profil",
                            fontSize = 11.sp,
                            fontWeight = if (isProfile) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = itemColors
                )
            }
        }
    }
}
