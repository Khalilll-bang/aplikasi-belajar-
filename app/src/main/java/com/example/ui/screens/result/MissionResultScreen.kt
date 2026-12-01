package com.example.ui.screens.result

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.ui.components.LuxuryCard
import com.example.ui.components.PremiumAppBackground
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ChampagneGoldLight
import com.example.ui.theme.ChampagneGoldSoft
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.Gold100
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold600
import com.example.ui.theme.Gold700
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.WarningOrange
import com.example.viewmodel.MainViewModel
import com.example.viewmodel.ScreenState

@Composable
fun MissionResultScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val result by viewModel.lastMissionResult.collectAsState()
    val mission by viewModel.activeMission.collectAsState()

    val isDark = isSystemInDarkTheme()
    val emeraldAccent = if (isDark) Emerald200 else Emerald800
    val goldAccent = if (isDark) Gold400 else Gold700

    BackHandler {
        viewModel.navigateTo(ScreenState.WORLD_MAP)
    }

    val scrollState = rememberScrollState()

    PremiumAppBackground(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Spacer(modifier = Modifier.height(6.dp))

                // Luxury Gold Trophy Medallion
                Box(
                    modifier = Modifier
                        .size(92.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(ChampagneGoldLight, Gold100)
                            )
                        )
                        .border(2.5.dp, ChampagneGold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🏆", fontSize = 44.sp)
                }

                Text(
                    text = "Luar Biasa, Misi Selesai!",
                    fontFamily = DisplayFontFamily,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = emeraldAccent,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "أَحْسَنْتَ صُنْعًا!",
                    fontFamily = ArabicFontFamily,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = goldAccent
                )

                Text(
                    text = "Anda berhasil menyelesaikan misi: ${mission?.titleAr ?: "Misi Pembelajaran"}",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                // XP & Score Luxury Card
                LuxuryCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = ChampagneGold.copy(alpha = 0.5f),
                    elevation = 4.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.ElectricBolt,
                                    contentDescription = null,
                                    tint = if (isDark) Gold400 else Gold600,
                                    modifier = Modifier.size(24.dp)
                                )
                                Text(
                                    text = "+${result?.xpEarned ?: 50}",
                                    fontFamily = DisplayFontFamily,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDark) Gold400 else Gold600
                                )
                            }
                            Text(
                                text = "Poin Pengalaman (XP)",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(38.dp)
                                .background(GoldBorderSubtle)
                        )

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Star,
                                    contentDescription = null,
                                    tint = emeraldAccent,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${result?.score ?: 95}%",
                                    fontFamily = DisplayFontFamily,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = emeraldAccent
                                )
                            }
                            Text(
                                text = "Skor Akurasi",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // 6 Maharah Skills Breakdown
                LuxuryCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Evaluasi 6 Keterampilan Bahasa Arab",
                            fontFamily = DisplayFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = emeraldAccent
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        ResultSkillBar(label = "Menyimak (Istima' - Listening)", score = result?.listeningScore ?: 90, color = Emerald800)
                        Spacer(modifier = Modifier.height(8.dp))
                        ResultSkillBar(label = "Berbicara (Kalam - Speaking)", score = result?.speakingScore ?: 85, color = Gold600)
                        Spacer(modifier = Modifier.height(8.dp))
                        ResultSkillBar(label = "Membaca (Qira'ah - Reading)", score = result?.readingScore ?: 95, color = Emerald800)
                        Spacer(modifier = Modifier.height(8.dp))
                        ResultSkillBar(label = "Menulis (Kitabah - Writing)", score = result?.writingScore ?: 88, color = Color(0xFF0284C7))
                        Spacer(modifier = Modifier.height(8.dp))
                        ResultSkillBar(label = "Kosakata (Mufradat - Vocabulary)", score = result?.vocabularyScore ?: 92, color = Color(0xFF8B5CF6))
                        Spacer(modifier = Modifier.height(8.dp))
                        ResultSkillBar(label = "Tata Bahasa (Qawa'id - Grammar)", score = result?.grammarScore ?: 89, color = Color(0xFFEC4899))
                    }
                }

                // Strengths & Recommendations Luxury Card
                LuxuryCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = if (isDark) Emerald900.copy(alpha = 0.5f) else ChampagneGoldSoft,
                    borderColor = ChampagneGold.copy(alpha = 0.45f)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "💪", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Kekuatan Utama: Kosakata ${result?.vocabularyScore ?: 92}%",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = emeraldAccent
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🎯", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Perlu Latihan: Kecepatan respon menyimak & berbicara",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = WarningOrange
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Saran Pengajar: Ulangi mendengarkan audio tanpa melihat teks Arab untuk melatih kepekaan telinga.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Navigation Actions
                Button(
                    onClick = { viewModel.navigateTo(ScreenState.WORLD_MAP) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("result_continue_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Emerald800)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, tint = ChampagneGoldLight)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Lanjut Eksplorasi di Peta Dunia",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                OutlinedButton(
                    onClick = { viewModel.navigateTo(ScreenState.DASHBOARD) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, GoldBorderSubtle)
                ) {
                    Text(
                        text = "Kembali ke Beranda",
                        color = emeraldAccent,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun ResultSkillBar(label: String, score: Int, color: Color) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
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
