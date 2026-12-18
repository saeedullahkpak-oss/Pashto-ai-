package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AntiqueGold
import kotlinx.coroutines.launch

@Composable
fun SongGeneratorScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val topics = listOf("اتڼ او جشن (Attan / Celebration)", "د وطن مینه (Patriotic)", "ښکلا او مینه (Romantic)", "رباب او نغمه (Folk Melodic)", "پسرلی (Spring / Nawroz)")
    val moods = listOf("مست او خوښ (Joyful / Fast)", "ارام او صوفیانه (Peaceful / Sufi)", "غمجن او حماسي (Nostalgic / Epic)")

    var selectedTopic by remember { mutableStateOf(topics.first()) }
    var selectedMood by remember { mutableStateOf(moods.first()) }
    var customDetail by remember { mutableStateOf("") }
    var generatedSong by remember { mutableStateOf("") }
    var isGenerating by remember { mutableStateOf(false) }

    fun generateSong() {
        isGenerating = true
        coroutineScope.launch {
            val prompt = """
                Write complete, catchy, and culturally authentic Pashto song lyrics.
                Topic: $selectedTopic
                Mood & Tempo: $selectedMood
                ${if (customDetail.isNotBlank()) "Specific Context: $customDetail" else ""}

                Please organize with professional song sections:
                1. د سندرې نوم (Song Title)
                2. د تال/مقام وړاندیز (Suggested musical scale/instruments e.g. Rabab, Mangay, Harmonium)
                3. بند ۱ (Verse 1)
                4. کورس / ترجیع بند (Chorus)
                5. بند ۲ (Verse 2)
                6. کورس (Chorus)
                7. اختتامي نغمه (Outro)
            """.trimIndent()

            val result = viewModel.repository.callAi(
                prompt = prompt,
                systemPrompt = "You are a celebrated Pashto lyricist and musical poet who understands authentic Pashto song rhythms and metrics."
            )
            isGenerating = false
            result.onSuccess { output ->
                generatedSong = output
            }.onFailure {
                generatedSong = "بښنه غواړم، د سندرې په چمتو کولو کې ستونزه راغله."
            }
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🎵 د پښتو سندرو جوړونکی (Song Generator)",
                subtitle = "د نویو سندرو شعرونه، ترجیع بند او د رباب نغمې",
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
                Text(
                    text = "د سندرې موضوع (Song Topic):",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(topics) { topic ->
                        FilterChip(
                            selected = selectedTopic == topic,
                            onClick = { selectedTopic = topic },
                            label = { Text(topic) },
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            item {
                Text(
                    text = "د سندرې انداز او خوند (Mood):",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(moods) { mood ->
                        FilterChip(
                            selected = selectedMood == mood,
                            onClick = { selectedMood = mood },
                            label = { Text(mood) },
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(18.dp))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "ځانګړی پیغام یا نوم (اختیاري):",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = customDetail,
                            onValueChange = { customDetail = it },
                            placeholder = { Text("لکه: د خیبر د درو یاد، د چنار سیوری، د کلي ماښام...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { generateSong() },
                            enabled = !isGenerating,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            if (isGenerating) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("شعر جوړېږي...")
                            } else {
                                Icon(Icons.Default.MusicNote, contentDescription = null, tint = AntiqueGold)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("د سندرې کلیمات جوړ کړئ (Generate Lyrics)", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Audio disclaimer note
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = "یادښت: دا برخه د پښتو سندرو بشپړ ادبي کلیمات او بندونه جوړوي. د غږیز تولید لپاره جلا سندرغاړي یا میوزیک سټوډیو ته اړتیا وي.",
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                    }
                }
            }

            if (generatedSong.isNotBlank()) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, AntiqueGold.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "🎵 جوړه شوې سندره",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = AntiqueGold
                                    )
                                )

                                Row {
                                    IconButton(
                                        onClick = {
                                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            clipboard.setPrimaryClip(ClipData.newPlainText("Pashto Song", generatedSong))
                                            Toast.makeText(context, "کاپي شو / Copied", Toast.LENGTH_SHORT).show()
                                        }
                                    ) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                                    }
                                    IconButton(
                                        onClick = {
                                            val sendIntent = Intent().apply {
                                                action = Intent.ACTION_SEND
                                                putExtra(Intent.EXTRA_TEXT, generatedSong)
                                                type = "text/plain"
                                            }
                                            context.startActivity(Intent.createChooser(sendIntent, "Share Song"))
                                        }
                                    ) {
                                        Icon(Icons.Default.Share, contentDescription = "Share")
                                    }
                                    IconButton(
                                        onClick = {
                                            viewModel.toggleFavorite(
                                                itemId = "SONG_${System.currentTimeMillis()}",
                                                itemType = "SONG",
                                                title = "$selectedTopic سندره",
                                                subtitle = selectedMood,
                                                content = generatedSong
                                            )
                                            Toast.makeText(context, "خوندي شو / Saved", Toast.LENGTH_SHORT).show()
                                        }
                                    ) {
                                        Icon(Icons.Default.BookmarkAdd, contentDescription = "Save")
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = generatedSong,
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        lineHeight = 26.sp,
                                        fontSize = 16.sp
                                    ),
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
