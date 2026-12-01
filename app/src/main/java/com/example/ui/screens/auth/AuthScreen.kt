package com.example.ui.screens.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.LuxuryCard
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
import com.example.ui.theme.Gold700
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.ObsidianJadeBg
import com.example.ui.theme.RoyalEmeraldDeep
import com.example.ui.theme.Sand50
import com.example.viewmodel.MainViewModel

@Composable
fun AuthScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    var isRegisterMode by remember { mutableStateOf(false) }

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var selectedLevel by remember { mutableStateOf("BEGINNER") } // BEGINNER or INTERMEDIATE
    var selectedRole by remember { mutableStateOf("STUDENT") } // STUDENT or TEACHER

    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    val isDark = isSystemInDarkTheme()
    val emeraldAccent = if (isDark) Emerald200 else Emerald800
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = if (isDark) {
                        listOf(RoyalEmeraldDeep, Emerald900, ObsidianJadeBg)
                    } else {
                        listOf(RoyalEmeraldDeep, Emerald800, Sand50)
                    }
                )
            )
            .testTag("auth_screen"),
        contentAlignment = Alignment.TopCenter
    ) {
        // Subtle arabesque silk watermark
        Image(
            painter = painterResource(id = R.drawable.img_arabesque_texture),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = if (isDark) 0.08f else 0.14f,
            modifier = Modifier.fillMaxSize()
        )

        // Geometric Islamic Octagram filigree & champagne radial glow behind emblem
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val center = Offset(w * 0.5f, h * 0.17f)

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(ChampagneGold.copy(alpha = 0.22f), Color.Transparent),
                    center = center,
                    radius = w * 0.55f
                ),
                radius = w * 0.55f,
                center = center
            )

            val starSize = w * 0.34f
            val strokeColor = ChampagneGold.copy(alpha = 0.16f)
            val stroke = Stroke(width = 1.2.dp.toPx())
            drawRect(
                color = strokeColor,
                topLeft = Offset(center.x - starSize / 2f, center.y - starSize / 2f),
                size = Size(starSize, starSize),
                style = stroke
            )
            rotate(degrees = 45f, pivot = center) {
                drawRect(
                    color = strokeColor,
                    topLeft = Offset(center.x - starSize / 2f, center.y - starSize / 2f),
                    size = Size(starSize, starSize),
                    style = stroke
                )
            }
        }

        Column(
            modifier = Modifier
                .widthIn(max = 480.dp)
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(14.dp))

            // Royal App Emblem / Badge
            Box(
                modifier = Modifier
                    .size(88.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(ChampagneGoldSoft, Color.White)
                        )
                    )
                    .border(2.5.dp, ChampagneGold, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "ع",
                    fontFamily = ArabicFontFamily,
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Bold,
                    color = RoyalEmeraldDeep
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Main Title
            Text(
                text = "عَرَبِيٌّ فِي حَيَاتِي",
                fontFamily = ArabicFontFamily,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Arabiyyun fī Ḥayātī",
                fontFamily = DisplayFontFamily,
                fontSize = 17.sp,
                color = ChampagneGoldLight,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "عِشِ المَوْقِفَ، تَكَلَّمْ بِالعَرَبِيَّةِ، تَعَلَّمْ مِنَ التَّجْرِبَةِ",
                fontFamily = ArabicFontFamily,
                fontSize = 13.sp,
                color = Emerald100.copy(alpha = 0.92f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(22.dp))

            // Luxury Auth Card
            LuxuryCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 24.dp,
                borderColor = ChampagneGold.copy(alpha = 0.45f),
                elevation = 8.dp
            ) {
                Column(modifier = Modifier.padding(22.dp)) {
                    Text(
                        text = if (isRegisterMode) "Daftar Akun Baru" else "Masuk ke Akun",
                        fontFamily = DisplayFontFamily,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = emeraldAccent
                    )
                    Text(
                        text = if (isRegisterMode) {
                            "Mulai perjalanan bahasa Arab interaktif Anda"
                        } else {
                            "Lanjutkan petualangan dan misi harian Anda"
                        },
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (isRegisterMode) {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text("Nama Lengkap") },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("register_name_input")
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Alamat Email") },
                        leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("auth_email_input")
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Kata Sandi") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("auth_password_input")
                    )

                    if (isRegisterMode) {
                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            label = { Text("Konfirmasi Kata Sandi") },
                            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Tingkat Kemampuan Bahasa Arab:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val levels = listOf("BEGINNER" to "Pemula (Mubtadi')", "INTERMEDIATE" to "Menengah (Mutawassit)")
                            levels.forEach { (key, label) ->
                                val isSel = selectedLevel == key
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { selectedLevel = key },
                                    color = if (isSel) Emerald800 else MaterialTheme.colorScheme.surfaceVariant,
                                    border = BorderStroke(
                                        1.dp,
                                        if (isSel) ChampagneGold else GoldBorderSubtle
                                    )
                                ) {
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp)) {
                                        Text(
                                            text = label,
                                            fontSize = 12.sp,
                                            fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                            color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Peran Pengguna:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val roles = listOf("STUDENT" to "Siswa / Pelajar", "TEACHER" to "Guru / Pengajar")
                            roles.forEach { (key, label) ->
                                val isSel = selectedRole == key
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { selectedRole = key },
                                    color = if (isSel) Gold700 else MaterialTheme.colorScheme.surfaceVariant,
                                    border = BorderStroke(
                                        1.dp,
                                        if (isSel) ChampagneGoldLight else GoldBorderSubtle
                                    )
                                ) {
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp)) {
                                        Text(
                                            text = label,
                                            fontSize = 12.sp,
                                            fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                            color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (errorMessage != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = errorMessage ?: "",
                            color = ErrorRed,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = {
                            errorMessage = null
                            if (!isRegisterMode) {
                                if (email.isBlank() || password.isBlank()) {
                                    errorMessage = "Silakan masukkan email dan kata sandi Anda."
                                    return@Button
                                }
                                isLoading = true
                                viewModel.login(
                                    email = email,
                                    pass = password,
                                    onSuccess = { isLoading = false },
                                    onError = { err ->
                                        isLoading = false
                                        errorMessage = err
                                    }
                                )
                            } else {
                                if (name.isBlank() || email.isBlank() || password.isBlank()) {
                                    errorMessage = "Harap isi semua kolom pendaftaran."
                                    return@Button
                                }
                                if (password != confirmPassword) {
                                    errorMessage = "Konfirmasi kata sandi tidak cocok!"
                                    return@Button
                                }
                                isLoading = true
                                viewModel.register(
                                    name = name,
                                    email = email,
                                    pass = password,
                                    level = selectedLevel,
                                    role = selectedRole,
                                    onSuccess = { isLoading = false },
                                    onError = { err ->
                                        isLoading = false
                                        errorMessage = err
                                    }
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("auth_submit_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Emerald800)
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                        } else {
                            Text(
                                text = if (isRegisterMode) "Daftar Akun Baru" else "Masuk ke Aplikasi",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    TextButton(
                        onClick = {
                            isRegisterMode = !isRegisterMode
                            errorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                    ) {
                        Text(
                            text = if (isRegisterMode) "Sudah punya akun? Masuk di sini" else "Belum punya akun? Daftar gratis sekarang",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isDark) Gold400 else Emerald700
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Masuk Cepat (Akun Demo Pengujian):",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                email = "ahmad@student.com"
                                password = "123456"
                                viewModel.login(email, password, {}, {})
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, GoldBorderSubtle)
                        ) {
                            Text(text = "Akun Siswa", fontSize = 12.sp)
                        }

                        OutlinedButton(
                            onClick = {
                                email = "ustadz@teacher.com"
                                password = "teacher123"
                                viewModel.login(email, password, {}, {})
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, GoldBorderSubtle)
                        ) {
                            Text(text = "Akun Guru", fontSize = 12.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
