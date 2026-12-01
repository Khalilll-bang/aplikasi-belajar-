package com.example.ui.screens.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.LuxuryCard
import com.example.ui.components.PremiumHeaderBanner
import com.example.ui.screens.dashboard.ArabicVoiceStudioCard
import com.example.ui.screens.dashboard.SkillProgressRow
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ChampagneGoldLight
import com.example.ui.theme.ChampagneGoldSoft
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold600
import com.example.ui.theme.Gold700
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.WarningOrange
import com.example.viewmodel.MainViewModel

@Composable
fun ProfileScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val user by viewModel.currentUser.collectAsState()
    val profile by viewModel.currentProfile.collectAsState()
    val completedIds by viewModel.completedMissionIds.collectAsState()
    val earnedIds by viewModel.earnedAchievementIds.collectAsState()

    val isDark = isSystemInDarkTheme()
    val emeraldAccent = if (isDark) Emerald200 else Emerald800
    val goldAccent = if (isDark) Gold400 else Gold700

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .testTag("profile_screen")
    ) {
        // Luxury Royal Emerald & Gold Header Banner
        PremiumHeaderBanner(applyStatusBarsPadding = true) {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Profil & Kemajuan Saya",
                            fontFamily = DisplayFontFamily,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "مَلَفُّ الإِنْجَازِ وَالمَهَارَاتِ اللُّغَوِيَّةِ",
                            fontFamily = ArabicFontFamily,
                            fontSize = 14.sp,
                            color = ChampagneGoldLight
                        )
                    }

                    Surface(
                        color = Color.White.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.55f))
                    ) {
                        Text(
                            text = "Lv.${profile?.currentLevel ?: 1}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = ChampagneGoldLight,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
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
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Avatar & Name Luxury Card
                LuxuryCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = ChampagneGold.copy(alpha = 0.45f),
                    elevation = 4.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(86.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        colors = listOf(ChampagneGoldSoft, Emerald100)
                                    )
                                )
                                .border(2.5.dp, ChampagneGold, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = profile?.avatar ?: "🧑‍🎓", fontSize = 42.sp)
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = user?.name ?: "Pelajar Pintar",
                            fontFamily = DisplayFontFamily,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = user?.email ?: "student@arabiyyun.com",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Surface(
                            color = if (isDark) Emerald900.copy(alpha = 0.7f) else ChampagneGoldSoft,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, GoldBorderSubtle)
                        ) {
                            Text(
                                text = if (user?.role == "TEACHER") "👨‍🏫 Akun Guru (Pengajar)" else "🧑‍🎓 Akun Pelajar (Siswa)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) ChampagneGoldLight else Emerald800,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                // Stats Overview Luxury Card
                LuxuryCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 18.dp, horizontal = 12.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ProfileStatColumn(
                            value = "${profile?.xp ?: 0}",
                            label = "Total XP",
                            color = if (isDark) Gold400 else Gold600
                        )
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(32.dp)
                                .background(GoldBorderSubtle)
                        )
                        ProfileStatColumn(
                            value = "${profile?.streak ?: 1} 🔥",
                            label = "Beruntun",
                            color = WarningOrange
                        )
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(32.dp)
                                .background(GoldBorderSubtle)
                        )
                        ProfileStatColumn(
                            value = "${completedIds.size}",
                            label = "Misi",
                            color = emeraldAccent
                        )
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(32.dp)
                                .background(GoldBorderSubtle)
                        )
                        ProfileStatColumn(
                            value = "${earnedIds.size}",
                            label = "Lencana",
                            color = goldAccent
                        )
                    }
                }

                // Arabic Voice Studio Card in Profile
                ArabicVoiceStudioCard(audioService = viewModel.audioService)

                // 6 Maharah Skills Progress (المهارات اللغوية الست)
                LuxuryCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Kemahiran 6 Keterampilan Bahasa Arab",
                            fontFamily = DisplayFontFamily,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = emeraldAccent
                        )
                        Text(
                            text = "المَهَارَاتُ اللُّغَوِيَّةُ السِّتُّ",
                            fontFamily = ArabicFontFamily,
                            fontSize = 13.sp,
                            color = goldAccent
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        SkillProgressRow(title = "Menyimak (Istima' - Listening)", score = profile?.listeningMastery ?: 70, color = Emerald800)
                        Spacer(modifier = Modifier.height(8.dp))
                        SkillProgressRow(title = "Berbicara (Kalam - Speaking)", score = profile?.speakingMastery ?: 65, color = Gold600)
                        Spacer(modifier = Modifier.height(8.dp))
                        SkillProgressRow(title = "Membaca (Qira'ah - Reading)", score = profile?.readingMastery ?: 80, color = Emerald700)
                        Spacer(modifier = Modifier.height(8.dp))
                        SkillProgressRow(title = "Menulis (Kitabah - Writing)", score = profile?.writingMastery ?: 70, color = Color(0xFF0284C7))
                        Spacer(modifier = Modifier.height(8.dp))
                        SkillProgressRow(title = "Kosakata (Mufradat - Vocabulary)", score = profile?.vocabularyMastery ?: 75, color = Color(0xFF8B5CF6))
                        Spacer(modifier = Modifier.height(8.dp))
                        SkillProgressRow(title = "Tata Bahasa (Qawa'id - Grammar)", score = profile?.grammarMastery ?: 68, color = Color(0xFFEC4899))
                    }
                }

                // Logout Button
                OutlinedButton(
                    onClick = { viewModel.logout() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("logout_btn"),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, ErrorRed.copy(alpha = 0.55f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorRed)
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.Logout, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Keluar dari Akun", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun ProfileStatColumn(
    value: String,
    label: String,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = color)
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
