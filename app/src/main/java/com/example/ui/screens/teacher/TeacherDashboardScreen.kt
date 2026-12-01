package com.example.ui.screens.teacher

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import com.example.data.model.UserEntity
import com.example.ui.components.LuxuryCard
import com.example.ui.components.PremiumHeaderBanner
import com.example.ui.screens.dashboard.SkillProgressRow
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ChampagneGoldLight
import com.example.ui.theme.ChampagneGoldSoft
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Gold100
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold700
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.WarningOrange
import com.example.viewmodel.MainViewModel

@Composable
fun TeacherDashboardScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val students by viewModel.studentList.collectAsState()
    val profiles by viewModel.allProfiles.collectAsState()
    val analytics = viewModel.getTeacherAnalytics()

    var inspectedStudent by remember { mutableStateOf<UserEntity?>(null) }

    val isDark = isSystemInDarkTheme()
    val emeraldAccent = if (isDark) Emerald200 else Emerald800
    val goldAccent = if (isDark) Gold400 else Gold700

    Column(
        modifier = modifier
            .fillMaxSize()
            .testTag("teacher_dashboard_screen")
    ) {
        // Luxury Royal Emerald & Gold Header Banner
        PremiumHeaderBanner(applyStatusBarsPadding = true) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(ChampagneGoldSoft, Emerald100)
                            )
                        )
                        .border(2.dp, ChampagneGold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🧑‍🏫", fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = "Panel Kendali Pengajar",
                        fontFamily = DisplayFontFamily,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Pantau performa siswa, 6 kemahiran bahasa & pembelajaran adaptif",
                        fontSize = 12.sp,
                        color = ChampagneGoldLight.copy(alpha = 0.92f)
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 840.dp)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Summary Analytics Grid
                item {
                    Text(
                        text = "Statistik Pembelajaran Platform",
                        fontFamily = DisplayFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AnalyticsStatCard(
                            title = "Total Siswa",
                            value = "${students.size}",
                            subtitle = "Siswa Aktif",
                            icon = "👥",
                            valueColor = emeraldAccent,
                            modifier = Modifier.weight(1f)
                        )

                        AnalyticsStatCard(
                            title = "Rata-rata XP",
                            value = "${analytics.averageXp}",
                            subtitle = "Poin XP",
                            icon = "⚡",
                            valueColor = goldAccent,
                            modifier = Modifier.weight(1f)
                        )

                        AnalyticsStatCard(
                            title = "Tingkat Selesai",
                            value = "${analytics.averageProgressPercent}%",
                            subtitle = "Kemajuan Materi",
                            icon = "📊",
                            valueColor = emeraldAccent,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Weak Points & Adaptive Focus
                item {
                    LuxuryCard(
                        modifier = Modifier.fillMaxWidth(),
                        containerColor = if (isDark) Color(0xFF231D0F) else Gold100.copy(alpha = 0.72f),
                        borderColor = ChampagneGold.copy(alpha = 0.55f)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Warning, contentDescription = null, tint = WarningOrange)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Analisis Kesulitan & Pembelajaran Adaptif",
                                    fontFamily = DisplayFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = goldAccent
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "• Keterampilan paling butuh bimbingan: ${analytics.weakestSkill}",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "• Misi paling menantang bagi siswa: ${analytics.mostChallengingMission}",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "• Kosakata paling sering salah: ${analytics.mostMissedVocab}",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Student Table Header
                item {
                    Text(
                        text = "Daftar Siswa & Laporan Kemahiran",
                        fontFamily = DisplayFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                // Students Items
                items(students) { student ->
                    val profile = profiles.find { it.userId == student.id }

                    LuxuryCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { inspectedStudent = student }
                            .testTag("student_row_${student.id}"),
                        cornerRadius = 16.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(Emerald100)
                                        .border(1.5.dp, ChampagneGold.copy(alpha = 0.7f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = profile?.avatar ?: "🧑‍🎓", fontSize = 20.sp)
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {
                                    Text(
                                        text = student.name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${student.email} • Level ${profile?.currentLevel ?: 1}",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "${profile?.xp ?: 0} XP",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = goldAccent
                                    )
                                    Text(
                                        text = "Menyimak: ${profile?.listeningMastery ?: 60}%",
                                        fontSize = 10.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    Icons.Default.ChevronRight,
                                    contentDescription = "Lihat detail",
                                    tint = ChampagneGold
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Student Detail Inspector Dialog
    inspectedStudent?.let { st ->
        val prof = profiles.find { it.userId == st.id }

        AlertDialog(
            onDismissRequest = { inspectedStudent = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = CircleShape,
                        color = Emerald100,
                        border = BorderStroke(1.5.dp, ChampagneGold),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(text = prof?.avatar ?: "🧑‍🎓", fontSize = 20.sp)
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = st.name,
                            fontFamily = DisplayFontFamily,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Laporan Kemahiran Bahasa Siswa",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Total Poin: ${prof?.xp ?: 0} XP | Beruntun: ${prof?.streak ?: 1} Hari",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = goldAccent
                    )
                    HorizontalDivider(color = GoldBorderSubtle)
                    SkillProgressRow(title = "Menyimak (Istima')", score = prof?.listeningMastery ?: 70, color = Emerald800)
                    SkillProgressRow(title = "Berbicara (Kalam)", score = prof?.speakingMastery ?: 65, color = Gold700)
                    SkillProgressRow(title = "Membaca (Qira'ah)", score = prof?.readingMastery ?: 80, color = Emerald800)
                    SkillProgressRow(title = "Menulis (Kitabah)", score = prof?.writingMastery ?: 70, color = Color(0xFF0284C7))
                    SkillProgressRow(title = "Kosakata (Mufradat)", score = prof?.vocabularyMastery ?: 75, color = Color(0xFF8B5CF6))
                    SkillProgressRow(title = "Tata Bahasa (Qawa'id)", score = prof?.grammarMastery ?: 68, color = Color(0xFFEC4899))
                }
            },
            confirmButton = {
                Button(
                    onClick = { inspectedStudent = null },
                    colors = ButtonDefaults.buttonColors(containerColor = Emerald800)
                ) {
                    Text("Tutup", color = Color.White)
                }
            }
        )
    }
}

@Composable
fun AnalyticsStatCard(
    title: String,
    value: String,
    subtitle: String,
    icon: String,
    modifier: Modifier = Modifier,
    valueColor: Color = Emerald800
) {
    LuxuryCard(
        modifier = modifier,
        cornerRadius = 16.dp
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = icon, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                fontFamily = DisplayFontFamily,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = valueColor
            )
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                fontSize = 9.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
