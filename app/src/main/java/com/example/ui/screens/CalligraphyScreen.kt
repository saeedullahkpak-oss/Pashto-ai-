package com.example.ui.screens

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AfghanEmerald
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.AntiqueGoldLight

data class CalligraphyTheme(
    val name: String,
    val bgBrush: Brush,
    val textColor: Color,
    val borderColor: Color
)

@Composable
fun CalligraphyScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val themes = remember {
        listOf(
            CalligraphyTheme(
                name = "لاجوردي (Lapis)",
                bgBrush = Brush.verticalGradient(listOf(Color(0xFF091D34), Color(0xFF133B63))),
                textColor = AntiqueGoldLight,
                borderColor = AntiqueGold
            ),
            CalligraphyTheme(
                name = "زمردي (Emerald)",
                bgBrush = Brush.verticalGradient(listOf(Color(0xFF092920), Color(0xFF175745))),
                textColor = Color(0xFFF1F5F9),
                borderColor = AntiqueGoldLight
            ),
            CalligraphyTheme(
                name = "یاقوتي (Crimson)",
                bgBrush = Brush.verticalGradient(listOf(Color(0xFF380911), Color(0xFF6B1B27))),
                textColor = Color(0xFFFFE0B2),
                borderColor = Color(0xFFFFD54F)
            ),
            CalligraphyTheme(
                name = "پوستکی (Parchment)",
                bgBrush = Brush.verticalGradient(listOf(Color(0xFFFBF4E6), Color(0xFFEADBBE))),
                textColor = Color(0xFF2C1E11),
                borderColor = Color(0xFF9E7844)
            )
        )
    }

    val sampleVerses = listOf(
        "د افغان په ننګ مې وتړله توره",
        "کر د ګلو کړه چې سیمه دې ګلزار شي",
        "ستا د عشق له وینو ډک شو زما زړه",
        "د دستار او د پګړۍ ننګ سړی کم دی"
    )

    val styles = listOf("نستعلیق (Nastaliq)", "نسخ (Naskh)", "ثلث (Thuluth)", "دیواني (Diwani)")

    var inputText by remember { mutableStateOf(sampleVerses.first()) }
    var selectedTheme by remember { mutableStateOf(themes.first()) }
    var selectedStyle by remember { mutableStateOf(styles.first()) }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🎨 پښتو خطاطي او پوسټر (Calligraphy)",
                subtitle = "ښکلي شعري پوسټرونه او خطاطي جوړ کړئ",
                onBack = { viewModel.navigateBack() }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(top = 10.dp, bottom = 80.dp)
        ) {
            // Text Input & Presets
            item {
                Text(
                    text = "مشهور بیتونه وټاکئ یا خپل متن ولیکئ:",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(sampleVerses) { verse ->
                        SuggestionChip(
                            onClick = { inputText = verse },
                            label = { Text(verse, fontSize = 12.sp) }
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("د خطاطۍ متن دلته ولیکئ...") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                )
            }

            // Theme & Style Row
            item {
                Text(
                    text = "د پوسټر رنګ او چوکاټ (Theme):",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(themes) { th ->
                        FilterChip(
                            selected = selectedTheme.name == th.name,
                            onClick = { selectedTheme = th },
                            label = { Text(th.name) },
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            item {
                Text(
                    text = "د خط ډول (Calligraphy Style):",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(styles) { st ->
                        FilterChip(
                            selected = selectedStyle == st,
                            onClick = { selectedStyle = st },
                            label = { Text(st) },
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            // Live Calligraphy Poster Canvas
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(3.dp, selectedTheme.borderColor, RoundedCornerShape(24.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(selectedTheme.bgBrush)
                            .padding(28.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "⚜️  پښتو ادبي خطاطي  ⚜️",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = selectedTheme.borderColor,
                                    letterSpacing = 1.5.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Text(
                                text = inputText,
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 24.sp,
                                    lineHeight = 36.sp,
                                    textAlign = TextAlign.Center
                                ),
                                color = selectedTheme.textColor
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Text(
                                text = "— $selectedStyle • پښتو AI —",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = selectedTheme.textColor.copy(alpha = 0.8f),
                                    fontStyle = FontStyle.Italic
                                )
                            )
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        val sendIntent = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TEXT, "✨ د پښتو خطاطۍ ښکلی بیت:\n\n\"$inputText\"\n\nخط: $selectedStyle\nد پښتو AI اپلیکیشن لخوا جوړ شوی.")
                            type = "text/plain"
                        }
                        context.startActivity(Intent.createChooser(sendIntent, "Share Poster Text"))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Default.Share, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("پوسټر شریک کړئ (Share Calligraphy)")
                }
            }
        }
    }
}
