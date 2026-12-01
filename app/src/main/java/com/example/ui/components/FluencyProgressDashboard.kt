package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.Emerald100
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Gold100
import com.example.ui.theme.Gold600
import com.example.ui.theme.Gold700
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningOrange

data class FluencyPoint(
    val dayLabel: String,
    val fluencyScore: Float, // 0 - 100
    val scenariosDone: Int,
    val vocabMastered: Int
)

@Composable
fun FluencyProgressDashboard(
    overallFluencyScore: Int,
    completedScenariosCount: Int,
    totalScenariosCount: Int,
    masteredVocabCount: Int,
    totalVocabCount: Int,
    modifier: Modifier = Modifier
) {
    var selectedMetricTab by remember { mutableStateOf(0) } // 0: Kelancaran Bahasa, 1: Penyelesaian Skenario, 2: Kosakata

    val weeklyData = listOf(
        FluencyPoint("Sen", 62f, 2, 8),
        FluencyPoint("Sel", 68f, 3, 14),
        FluencyPoint("Rab", 73f, 5, 20),
        FluencyPoint("Kam", 79f, 6, 28),
        FluencyPoint("Jum", 84f, 8, 35),
        FluencyPoint("Sab", 88f, 10, 42),
        FluencyPoint("Min", overallFluencyScore.toFloat().coerceAtLeast(90f), completedScenariosCount, masteredVocabCount)
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("fluency_progress_dashboard"),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, GoldBorderSubtle),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Header with Icon & Indonesian Title
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(Emerald100),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.TrendingUp,
                            contentDescription = null,
                            tint = Emerald800,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Grafik Kemajuan & Kelancaran",
                            fontFamily = DisplayFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Pantauan kelancaran bahasa, skenario, & kosakata",
                            fontSize = 11.sp,
                            color = Color.Gray
                        )
                    }
                }

                Surface(
                    color = Emerald100,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "+18% Minggu Ini",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Emerald800,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Metric Tabs: Kelancaran, Skenario, Kosakata
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val tabs = listOf(
                    Triple(0, "Kelancaran", "📈"),
                    Triple(1, "Skenario", "🎭"),
                    Triple(2, "Kosakata", "📚")
                )
                tabs.forEach { (index, title, icon) ->
                    val isSelected = selectedMetricTab == index
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selectedMetricTab = index },
                        color = if (isSelected) Emerald800 else MaterialTheme.colorScheme.surfaceVariant,
                        tonalElevation = if (isSelected) 3.dp else 1.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(text = icon, fontSize = 13.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = title,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Main Visualizer Chart
            when (selectedMetricTab) {
                0 -> {
                    // Line Graph: Language Fluency Score Over Time
                    FluencyLineChart(
                        data = weeklyData,
                        currentScore = overallFluencyScore
                    )
                }
                1 -> {
                    // Bar Graph: Scenario Completion Tracking
                    ScenarioBarChart(
                        completed = completedScenariosCount,
                        total = totalScenariosCount
                    )
                }
                2 -> {
                    // Progress & Breakdown: Vocabulary Mastery Over Time
                    VocabularyMasteryChart(
                        mastered = masteredVocabCount,
                        total = totalVocabCount
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 3-Metric Summary Footer
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "$overallFluencyScore%", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Emerald800)
                    Text(text = "Tingkat Fasih", fontSize = 10.sp, color = Color.Gray)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "$completedScenariosCount / $totalScenariosCount", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Gold700)
                    Text(text = "Skenario Selesai", fontSize = 10.sp, color = Color.Gray)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "$masteredVocabCount Kata", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0284C7))
                    Text(text = "Kosakata Aktif", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
private fun FluencyLineChart(
    data: List<FluencyPoint>,
    currentScore: Int
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Kurva Kelancaran Bahasa (7 Hari Terakhir)",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Skor Terkini: $currentScore%",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Emerald800
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Canvas Area Line Chart
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val width = size.width
                val height = size.height
                val maxScore = 100f

                val stepX = width / (data.size - 1)
                val points = data.mapIndexed { index, point ->
                    val x = index * stepX
                    val y = height - (point.fluencyScore / maxScore * height)
                    Offset(x, y)
                }

                // Fill gradient area below the curve
                val fillPath = Path().apply {
                    moveTo(0f, height)
                    points.forEachIndexed { index, point ->
                        if (index == 0) lineTo(point.x, point.y) else lineTo(point.x, point.y)
                    }
                    lineTo(width, height)
                    close()
                }

                drawPath(
                    path = fillPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF047857).copy(alpha = 0.35f),
                            Color(0xFF047857).copy(alpha = 0.02f)
                        )
                    )
                )

                // Line stroke
                val strokePath = Path().apply {
                    points.forEachIndexed { index, point ->
                        if (index == 0) moveTo(point.x, point.y) else lineTo(point.x, point.y)
                    }
                }

                drawPath(
                    path = strokePath,
                    color = Color(0xFF047857),
                    style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                )

                // Draw dots on each day point
                points.forEach { pt ->
                    drawCircle(
                        color = Color.White,
                        radius = 4.dp.toPx(),
                        center = pt
                    )
                    drawCircle(
                        color = Color(0xFF047857),
                        radius = 3.dp.toPx(),
                        center = pt
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Days of Week Labels
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            data.forEach { point ->
                Text(
                    text = point.dayLabel,
                    fontSize = 10.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun ScenarioBarChart(
    completed: Int,
    total: Int
) {
    val levels = listOf(
        Triple("Level 1: Harian", 4, 4),
        Triple("Level 2: Akademik", 3, 4),
        Triple("Level 3: Publik", 3, 5),
        Triple("Level 4: Transportasi", 2, 5),
        Triple("Level 5: Sosial", 2, 3),
        Triple("Level 6: Utama", 1, 1)
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "Kemajuan Penyelesaian Skenario Berdasarkan Level",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )

        levels.forEach { (levelName, done, lvlTotal) ->
            val ratio = done.toFloat() / lvlTotal
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = levelName, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface)
                    Text(text = "$done / $lvlTotal Skenario", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Emerald800)
                }
                Spacer(modifier = Modifier.height(3.dp))
                LinearProgressIndicator(
                    progress = { ratio },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = if (ratio >= 1.0f) SuccessGreen else Emerald800,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }
    }
}

@Composable
private fun VocabularyMasteryChart(
    mastered: Int,
    total: Int
) {
    val learning = (total * 0.35f).toInt()
    val needReview = (total - mastered - learning).coerceAtLeast(0)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Distribusi Penguasaan Kosakata Kontekstual",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )

        // Triple progress breakdown bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(14.dp)
                .clip(RoundedCornerShape(7.dp))
        ) {
            val totalFloat = total.coerceAtLeast(1).toFloat()
            val masteredWeight = mastered / totalFloat
            val learningWeight = learning / totalFloat
            val reviewWeight = needReview / totalFloat

            Box(
                modifier = Modifier
                    .weight(masteredWeight.coerceAtLeast(0.05f))
                    .fillMaxHeight()
                    .background(SuccessGreen)
            )
            Box(
                modifier = Modifier
                    .weight(learningWeight.coerceAtLeast(0.05f))
                    .fillMaxHeight()
                    .background(Gold600)
            )
            Box(
                modifier = Modifier
                    .weight(reviewWeight.coerceAtLeast(0.05f))
                    .fillMaxHeight()
                    .background(WarningOrange)
            )
        }

        // Legend row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(SuccessGreen))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Fasih ($mastered)", fontSize = 10.sp, color = Color.Gray)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(Gold600))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Sedang Belajar ($learning)", fontSize = 10.sp, color = Color.Gray)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(WarningOrange))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Perlu Review ($needReview)", fontSize = 10.sp, color = Color.Gray)
            }
        }
    }
}
