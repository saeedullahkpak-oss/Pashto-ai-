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
fun PoetryGeneratorScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val topics = listOf("وطن (Homeland)", "مور (Mother)", "مینه (Love)", "ملګرتیا (Friendship)", "طبیعت (Nature)", "پښتونوالي (Culture)", "هیله (Hope)")
    val styles = listOf("غزل (Ghazal)", "لنډۍ (Landay-style)", "نظم (Nazm)", "ازاد شعر (Modern)")

    var selectedTopic by remember { mutableStateOf(topics.first()) }
    var selectedStyle by remember { mutableStateOf(styles.first()) }
    var customNotes by remember { mutableStateOf("") }
    var generatedPoem by remember { mutableStateOf("") }
    var isGenerating by remember { mutableStateOf(false) }

    fun generatePoetry() {
        isGenerating = true
        coroutineScope.launch {
            val prompt = """
                Write an authentic, beautiful, and original Pashto poem.
                Topic: $selectedTopic
                Poetic Style / Form: $selectedStyle
                ${if (customNotes.isNotBlank()) "User's Custom Guidance: $customNotes" else ""}

                Important instructions:
                - Use classic Pashto vocabulary, correct rhyming (قافیه او ردیف) if Ghazal, or traditional meter.
                - Format clearly with centered or couplet lines.
                - Add a title in Pashto.
                - Keep it culturally respectful, poetic, and moving.
            """.trimIndent()

            val result = viewModel.repository.callAi(
                prompt = prompt,
                systemPrompt = "You are a master Pashto classical and modern poet like Khushal Khan and Ghani Khan. You compose touching, authentic Pashto poetry."
            )
            isGenerating = false
            result.onSuccess { text ->
                generatedPoem = text
            }.onFailure {
                generatedPoem = "بښنه غواړم، د شعر جوړولو پر مهال ستونزه راغله. مهرباني وکړئ بیا هڅه وکړئ."
            }
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "📝 د پښتو شاعرۍ جوړونکی (Poetry AI)",
                subtitle = "غزل، لنډۍ او ازاد شعرونه په هوښیاره بڼه",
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
                    text = "موضوع وټاکئ (Select Topic):",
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
                    text = "د شعر صنف (Poetic Style):",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(styles) { style ->
                        FilterChip(
                            selected = selectedStyle == style,
                            onClick = { selectedStyle = style },
                            label = { Text(style) },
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
                            text = "ځانګړې غوښتنه یا کلیمه (اختیاري):",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = customNotes,
                            onValueChange = { customNotes = it },
                            placeholder = { Text("که کوم ځانګړی نوم یا احساس غواړئ دلته یې ولیکئ...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { generatePoetry() },
                            enabled = !isGenerating,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            if (isGenerating) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("شعر جوړېږي...")
                            } else {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = AntiqueGold)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("شعر جوړ کړئ (Generate Poem)", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            if (generatedPoem.isNotBlank()) {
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
                                    text = "✨ نوی جوړ شوی شعر",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = AntiqueGold
                                    )
                                )

                                Row {
                                    IconButton(
                                        onClick = {
                                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            clipboard.setPrimaryClip(ClipData.newPlainText("Pashto Poetry", generatedPoem))
                                            Toast.makeText(context, "کاپي شو / Copied", Toast.LENGTH_SHORT).show()
                                        }
                                    ) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                                    }
                                    IconButton(
                                        onClick = {
                                            val sendIntent = Intent().apply {
                                                action = Intent.ACTION_SEND
                                                putExtra(Intent.EXTRA_TEXT, generatedPoem)
                                                type = "text/plain"
                                            }
                                            context.startActivity(Intent.createChooser(sendIntent, "Share Poem"))
                                        }
                                    ) {
                                        Icon(Icons.Default.Share, contentDescription = "Share")
                                    }
                                    IconButton(
                                        onClick = {
                                            viewModel.toggleFavorite(
                                                itemId = "POEM_${System.currentTimeMillis()}",
                                                itemType = "POETRY",
                                                title = "$selectedTopic ($selectedStyle)",
                                                subtitle = "AI جوړ شوی شعر",
                                                content = generatedPoem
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
                                    text = generatedPoem,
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
