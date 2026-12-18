package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.FeatureCard
import com.example.ui.components.SectionHeader
import com.example.ui.state.AppLanguage
import com.example.ui.state.PashtoViewModel
import com.example.ui.state.Screen
import com.example.ui.state.Strings
import com.example.ui.theme.AfghanEmerald
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.LapisPrimary

data class HomeFeatureItem(
    val titlePs: String,
    val titleEn: String,
    val icon: ImageVector,
    val color: Color,
    val targetScreen: Screen,
    val badge: String? = null
)

@Composable
fun HomeScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val selectedLang by viewModel.selectedLanguage.collectAsState()
    val wordOfTheDay by viewModel.wordOfTheDay.collectAsState()
    val favorites by viewModel.favorites.collectAsState()

    val isWordFav = favorites.any { it.id == "WORD_${wordOfTheDay.id}" }

    val features = remember {
        listOf(
            HomeFeatureItem("🤖 AI Chat", "Pashto AI Assistant", Icons.Default.SmartToy, Color(0xFF2563EB), Screen.AiChat, "AI"),
            HomeFeatureItem("📜 تاریخ", "Pashto History", Icons.Default.MenuBook, Color(0xFF0D9488), Screen.History),
            HomeFeatureItem("👤 مشهور پښتانه", "Famous Pashtuns", Icons.Default.Person, Color(0xFFD97706), Screen.FamousPashtuns),
            HomeFeatureItem("🏛️ تاریخي ځایونه", "Historical Places", Icons.Default.AccountBalance, Color(0xFF7C3AED), Screen.HistoricalPlaces),
            HomeFeatureItem("🏺 لرغونی پېښور", "Ancient Peshawar", Icons.Default.Castle, Color(0xFFB45309), Screen.AncientPeshawar, "پېښور"),
            HomeFeatureItem("🌍 افغانستان او پښتونخوا", "Afghanistan & Regions", Icons.Default.Public, Color(0xFF059669), Screen.Regions),
            HomeFeatureItem("🎭 کلتور", "Pashtun Culture & Ethics", Icons.Default.TheaterComedy, Color(0xFFDC2626), Screen.Culture),
            HomeFeatureItem("📚 ادب", "Pashto Literature & Poetry", Icons.Default.AutoStories, Color(0xFF4F46E5), Screen.Literature),
            HomeFeatureItem("📕 قاموس", "Pashto Dictionary", Icons.Default.Spellcheck, Color(0xFF0891B2), Screen.Dictionary),
            HomeFeatureItem("🗣️ لهجې", "Pashto Dialects", Icons.Default.RecordVoiceOver, Color(0xFF9333EA), Screen.Dialects),
            HomeFeatureItem("🌐 ژباړونکی", "Translator (Urdu/Eng/Ar)", Icons.Default.Translate, Color(0xFF2563EB), Screen.Translator, "Live"),
            HomeFeatureItem("✍️ لیکلو مرستیال", "Writing Assistant", Icons.Default.EditNote, Color(0xFF16A34A), Screen.WritingAssistant),
            HomeFeatureItem("📝 شاعري", "AI Poetry Generator", Icons.Default.Create, Color(0xFFE11D48), Screen.PoetryGenerator, "AI"),
            HomeFeatureItem("🎵 سندرې", "AI Song & Lyrics Maker", Icons.Default.MusicNote, Color(0xFFD97706), Screen.SongGenerator),
            HomeFeatureItem("📖 کیسې", "Pashto Story Generator", Icons.Default.LocalLibrary, Color(0xFF0D9488), Screen.StoryGenerator),
            HomeFeatureItem("📚 پښتو زده کړه", "Learn Pashto", Icons.Default.School, Color(0xFF059669), Screen.LearnPashto, "Lessons"),
            HomeFeatureItem("🧠 Quiz", "AI Knowledge Quiz", Icons.Default.Psychology, Color(0xFF7C3AED), Screen.AiQuiz, "Game"),
            HomeFeatureItem("🎙️ Voice AI", "Speech & Voice Assistant", Icons.Default.Mic, Color(0xFFEA580C), Screen.VoiceAi),
            HomeFeatureItem("⏳ Timeline", "Historical Timeline", Icons.Default.Timeline, Color(0xFF4B5563), Screen.Timeline),
            HomeFeatureItem("🗺️ Historical Map", "Map Exploration", Icons.Default.Map, Color(0xFF0284C7), Screen.HistoricalMap),
            HomeFeatureItem("🔎 Research", "AI In-Depth Research", Icons.Default.Search, Color(0xFF2563EB), Screen.ResearchMode, "Deep"),
            HomeFeatureItem("🎨 Calligraphy", "Poster & Calligraphy", Icons.Default.Palette, Color(0xFFB45309), Screen.Calligraphy),
            HomeFeatureItem("👦 ماشومان", "Kids Pashto", Icons.Default.ChildCare, Color(0xFFEC4899), Screen.KidsPashto, "Kids"),
            HomeFeatureItem("⭐ خوښ شوي", "Saved Favorites", Icons.Default.Star, Color(0xFFF59E0B), Screen.Favorites),
            HomeFeatureItem("💬 خبرو تاریخچه", "Chat History", Icons.Default.Forum, Color(0xFF6366F1), Screen.ChatHistory),
            HomeFeatureItem("🔍 ټولیز لټون", "Global Search", Icons.Default.ManageSearch, Color(0xFF0D9488), Screen.GlobalSearch),
            HomeFeatureItem("⚙️ ترتیبات", "Settings & Language", Icons.Default.Settings, Color(0xFF6B7280), Screen.Settings)
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 90.dp)
    ) {
        // App Header Branding
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_pashto_ai_logo),
                            contentDescription = "Pashto AI Logo",
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .border(1.dp, AntiqueGold.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                        )
                        Column {
                            Text(
                                text = Strings.appTitle(selectedLang),
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 0.5.sp
                                ),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = Strings.appTagline(selectedLang),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Medium
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        IconButton(onClick = { viewModel.navigateTo(Screen.GlobalSearch) }) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search",
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        IconButton(onClick = { viewModel.navigateTo(Screen.Settings) }) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Settings",
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Quick AI Hero Banner
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.navigateTo(Screen.AiChat) }
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.pashto_hero_banner_1789733655489),
                        contentDescription = "Peshawar Bala Hisar Banner",
                        modifier = Modifier.matchParentSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color(0xCC091D34),
                                        Color(0xF0092920)
                                    )
                                )
                            )
                            .padding(20.dp)
                    ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = AntiqueGold.copy(alpha = 0.25f)
                            ) {
                                Text(
                                    text = "🤖 Pashto AI Assistant",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "هر څه وپوښتئ! د تاریخ، کلتور، ادب او شعر ځوابونه",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Ask anything in Pashto, Urdu, or English with authentic cultural depth",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { viewModel.navigateTo(Screen.AiChat) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = AntiqueGold,
                                    contentColor = Color.Black
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("خبرې پیل کړئ (Start Chat)", fontWeight = FontWeight.Bold)
                            }
                            OutlinedButton(
                                onClick = { viewModel.navigateTo(Screen.PoetryGenerator) },
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.6f)),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("شعر جوړول")
                            }
                        }
                    }
                }
            }
        }
    }

        // Word of the Day Card
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(18.dp))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.MenuBook,
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = Strings.wordOfTheDay(selectedLang),
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        IconButton(
                            onClick = {
                                viewModel.toggleFavorite(
                                    itemId = wordOfTheDay.id,
                                    itemType = "WORD",
                                    title = wordOfTheDay.pashto,
                                    subtitle = wordOfTheDay.english,
                                    content = wordOfTheDay.examplePashto
                                )
                            },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = if (isWordFav) Icons.Default.Star else Icons.Outlined.StarBorder,
                                contentDescription = "Favorite",
                                tint = if (isWordFav) AntiqueGold else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = wordOfTheDay.pashto,
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Text(
                            text = "(${wordOfTheDay.pronunciation})",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "اردو: ${wordOfTheDay.urdu}  •  EN: ${wordOfTheDay.english}",
                        style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "بېلګه: \"${wordOfTheDay.examplePashto}\"",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }

        // Section Title: Major Features
        item {
            SectionHeader(
                title = "اصلي برخې او اسانتیاوې (All Features)",
                subtitle = "ټولې ۲۷ برخې چمتو او فعالې دي"
            )
        }

        // 27 Feature Cards List
        items(features.chunked(2).size) { rowIndex ->
            val first = features[rowIndex * 2]
            val second = features.getOrNull(rowIndex * 2 + 1)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    FeatureCard(
                        titlePs = first.titlePs,
                        titleEn = first.titleEn,
                        icon = first.icon,
                        iconColor = first.color,
                        badgeText = first.badge,
                        onClick = { viewModel.navigateTo(first.targetScreen) }
                    )
                }
                if (second != null) {
                    Box(modifier = Modifier.weight(1f)) {
                        FeatureCard(
                            titlePs = second.titlePs,
                            titleEn = second.titleEn,
                            icon = second.icon,
                            iconColor = second.color,
                            badgeText = second.badge,
                            onClick = { viewModel.navigateTo(second.targetScreen) }
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
