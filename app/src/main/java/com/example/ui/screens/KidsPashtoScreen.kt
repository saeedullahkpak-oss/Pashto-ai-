package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AfghanEmerald
import com.example.ui.theme.AntiqueGold

data class KidWord(
    val letter: String,
    val word: String,
    val emoji: String,
    val english: String,
    val color: Color
)

@Composable
fun KidsPashtoScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    val kidsWords = remember {
        listOf(
            KidWord("ا", "انار (Anaar)", "🍎", "Pomegranate", Color(0xFFEF4444)),
            KidWord("ب", "بلبل (Bulbul)", "🐦", "Nightingale", Color(0xFF3B82F6)),
            KidWord("پ", "پیشو (Peesho)", "🐱", "Kitten", Color(0xFFF59E0B)),
            KidWord("ت", "توت (Toot)", "🍓", "Mulberry", Color(0xFF10B981)),
            KidWord("ټ", "ټوکۍ (Tokai)", "🧺", "Basket", Color(0xFF8B5CF6)),
            KidWord("ج", "جګه (Jaga)", "🦒", "Tall / Giraffe", Color(0xFFEC4899)),
            KidWord("چ", "چرګه (Charga)", "🐔", "Hen", Color(0xFF06B6D4)),
            KidWord("څ", "څانګه (Tsanga)", "🌿", "Branch", Color(0xFF84CC16)),
            KidWord("ځ", "ځنګل (Zangal)", "🌲", "Forest", Color(0xFF14B8A6)),
            KidWord("ډ", "ډمبکی (Dambakay)", "🪘", "Little Drum", Color(0xFFF97316)),
            KidWord("ږ", "ږلۍ (Zhalai)", "❄️", "Hailstorm", Color(0xFF6366F1)),
            KidWord("ښ", "ښوونځی (Khowanzai)", "🏫", "School", Color(0xFF0EA5E9))
        )
    }

    val numbers = remember {
        listOf(
            Triple("۱", "یو (Yao)", "1"),
            Triple("۲", "دوه (Dwa)", "2"),
            Triple("۳", "درې (Dre)", "3"),
            Triple("۴", "څلور (Tsalor)", "4"),
            Triple("۵", "پنځه (Pinza)", "5"),
            Triple("۶", "شپږ (Shpag)", "6"),
            Triple("۷", "اووه (Owa)", "7"),
            Triple("۸", "اته (Ata)", "8"),
            Triple("۹", "نهه (Naha)", "9"),
            Triple("۱۰", "لس (Las)", "10")
        )
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🧒 د ماشومانو پښتو (Kids Pashto)",
                subtitle = "د ژبې ښکلې الفبا، ټکي او خوندور نکلونه",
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
            item {
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.clip(RoundedCornerShape(14.dp))
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("🔤 الفبا او توري", fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("🔢 شمېرې (Numbers)", fontWeight = FontWeight.Bold) }
                    )
                }
            }

            if (selectedTab == 0) {
                items(kidsWords.chunked(2)) { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        pair.forEach { item ->
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                modifier = Modifier
                                    .weight(1f)
                                    .border(1.dp, item.color.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(54.dp)
                                            .clip(CircleShape)
                                            .background(item.color.copy(alpha = 0.15f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(text = item.emoji, fontSize = 28.sp)
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = item.letter,
                                        style = MaterialTheme.typography.headlineMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = item.color
                                        )
                                    )
                                    Text(
                                        text = item.word,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = item.english,
                                        style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    AskAiButton(
                        topicTitle = "د ماشومانو لپاره د یوه ښکلي نکل غوښتنه وکړئ",
                        onClick = {
                            viewModel.askAiAboutTopic(
                                "د ماشومانو لپاره اخلاقي نکل",
                                "مهرباني وکړئ د ماشومانو لپاره په اسانه او خوږه پښتو کې یو خوندور او اخلاقي نکل ولیکئ."
                            )
                        }
                    )
                }
            } else {
                items(numbers) { num ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = num.first,
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            )
                            Text(
                                text = num.second,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = num.third,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
