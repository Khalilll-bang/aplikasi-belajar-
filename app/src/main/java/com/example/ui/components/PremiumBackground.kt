package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Emerald900
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.ObsidianJadeBg
import com.example.ui.theme.ObsidianJadeSurface
import com.example.ui.theme.RoyalEmeraldDeep
import com.example.ui.theme.Sand100
import com.example.ui.theme.Sand50

/**
 * Atmospheric luxury backdrop combining warm silk / obsidian jade gradients,
 * bespoke arabesque texture watermark, and geometric Islamic star filigree.
 */
@Composable
fun PremiumAppBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = isSystemInDarkTheme()

    val baseBrush = if (isDark) {
        Brush.verticalGradient(
            colors = listOf(
                RoyalEmeraldDeep,
                ObsidianJadeBg,
                ObsidianJadeSurface
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Sand50,
                Sand100.copy(alpha = 0.85f),
                Emerald50.copy(alpha = 0.7f)
            )
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(baseBrush)
    ) {
        // Subtle luxury texture layer
        Image(
            painter = painterResource(id = R.drawable.img_arabesque_texture),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = if (isDark) 0.06f else 0.20f,
            modifier = Modifier.fillMaxSize()
        )

        // Geometric Islamic Octagram & Ambient Radial Glow
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft golden ambient glow at top-right
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        ChampagneGold.copy(alpha = if (isDark) 0.12f else 0.14f),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.88f, h * 0.10f),
                    radius = w * 0.65f
                ),
                radius = w * 0.65f,
                center = Offset(w * 0.88f, h * 0.10f)
            )

            // Soft emerald ambient glow at bottom-left
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Emerald700.copy(alpha = if (isDark) 0.18f else 0.08f),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.10f, h * 0.88f),
                    radius = w * 0.70f
                ),
                radius = w * 0.70f,
                center = Offset(w * 0.10f, h * 0.88f)
            )

            // Delicate Rub el Hizb (8-point geometric star) filigree in top-right corner
            val starCenter = Offset(w * 0.92f, h * 0.08f)
            val squareSize = w * 0.24f
            val strokeColor = ChampagneGold.copy(alpha = if (isDark) 0.10f else 0.14f)
            val strokeStyle = Stroke(width = 1.2.dp.toPx())

            drawRect(
                color = strokeColor,
                topLeft = Offset(starCenter.x - squareSize / 2f, starCenter.y - squareSize / 2f),
                size = Size(squareSize, squareSize),
                style = strokeStyle
            )
            rotate(degrees = 45f, pivot = starCenter) {
                drawRect(
                    color = strokeColor,
                    topLeft = Offset(starCenter.x - squareSize / 2f, starCenter.y - squareSize / 2f),
                    size = Size(squareSize, squareSize),
                    style = strokeStyle
                )
            }
            drawCircle(
                color = strokeColor,
                radius = squareSize * 0.68f,
                center = starCenter,
                style = strokeStyle
            )
        }

        content()
    }
}

/**
 * Luxury gradient header banner with Islamic geometric filigree & champagne-gold bottom trim.
 */
@Composable
fun PremiumHeaderBanner(
    modifier: Modifier = Modifier,
    applyStatusBarsPadding: Boolean = true,
    accentColors: List<Color> = listOf(RoyalEmeraldDeep, Emerald900, Emerald800),
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Brush.linearGradient(colors = accentColors))
    ) {
        // Subtle filigree pattern inside header
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            val ornamentCenter = Offset(w * 0.92f, h * 0.45f)
            val r = h * 0.55f
            val lineColor = ChampagneGold.copy(alpha = 0.16f)
            val stroke = Stroke(width = 1.dp.toPx())

            drawCircle(color = lineColor, radius = r, center = ornamentCenter, style = stroke)
            drawCircle(color = lineColor, radius = r * 0.72f, center = ornamentCenter, style = stroke)
            rotate(45f, pivot = ornamentCenter) {
                drawRect(
                    color = lineColor,
                    topLeft = Offset(ornamentCenter.x - r * 0.5f, ornamentCenter.y - r * 0.5f),
                    size = Size(r, r),
                    style = stroke
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (applyStatusBarsPadding) Modifier.statusBarsPadding() else Modifier)
        ) {
            content()
        }

        // Champagne Gold bottom hairline accent
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(1.5.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            ChampagneGold.copy(alpha = 0.25f),
                            ChampagneGold.copy(alpha = 0.85f),
                            ChampagneGold.copy(alpha = 0.25f)
                        )
                    )
                )
        )
    }
}

/**
 * Reusable luxury card container with subtle champagne-gold hairline border & soft depth.
 */
@Composable
fun LuxuryCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    cornerRadius: Dp = 20.dp,
    borderColor: Color = GoldBorderSubtle,
    elevation: Dp = 3.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(cornerRadius),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
        content = content
    )
}
