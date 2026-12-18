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
fun StoryGeneratorScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val categories = listOf(
        "تاریخي الهام (Historical-inspired)",
        "ولسي نکل (Folk Legend)",
        "د زړورتیا او سفر کیسه (Adventure)",
        "د ماشومانو اخلاقي نکل (Children's Moral)",
        "د کلي او حجرې نکل (Village Life)"
    )

    var selectedCategory by remember { mutableStateOf(categories.first()) }
    var userPrompt by remember { mutableStateOf("") }
    var generatedStory by remember { mutableStateOf("") }
    var isGenerating by remember { mutableStateOf(false) }

    fun generateStory() {
        isGenerating = true
        coroutineScope.launch {
            val prompt = """
                Write an engaging, culturally rich original Pashto story (نکل).
                Genre: $selectedCategory
                ${if (userPrompt.isNotBlank()) "User's Plot Direction: $userPrompt" else ""}

                Guidelines:
                - Add an authentic Pashto title.
                - State clearly at the top that this is a literary fictional story (خیالي نکل).
                - Use descriptive Pashto prose, engaging characters, natural dialogues, and a meaningful cultural or moral conclusion.
            """.trimIndent()

            val result = viewModel.repository.callAi(
                prompt = prompt,
                systemPrompt = "You are a master Pashto story teller (د کیسو او نکلونو استاد). You write captivating, traditional, and imaginative stories."
            )
            isGenerating = false
            result.onSuccess { output ->
                generatedStory = output
            }.onFailure {
                generatedStory = "بښنه غواړم، د کیسې په جوړولو کې ستونزه رامنځته شوه."
            }
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "📖 د پښتو کیسو جوړونکی (Story AI)",
                subtitle = "ولسي نکلونه، تاریخي او اخلاقي داستانونه",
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
                    text = "د کیسې صنف او ژانر (Category):",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat) },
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
                            text = "د کيسې اصلي موضوع یا اتل (اختیاري):",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = userPrompt,
                            onValueChange = { userPrompt = it },
                            placeholder = { Text("لکه: د سپین غره ښکاری، د اباسین پر غاړه یو کاروان...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { generateStory() },
                            enabled = !isGenerating,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            if (isGenerating) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("کیسه لیکل کېږي...")
                            } else {
                                Icon(Icons.Default.AutoStories, contentDescription = null, tint = AntiqueGold)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("کیسه جوړه کړئ (Generate Story)", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            if (generatedStory.isNotBlank()) {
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
                                    text = "📖 نوی نکل / کیسه",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = AntiqueGold
                                    )
                                )

                                Row {
                                    IconButton(
                                        onClick = {
                                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            clipboard.setPrimaryClip(ClipData.newPlainText("Pashto Story", generatedStory))
                                            Toast.makeText(context, "کاپي شو / Copied", Toast.LENGTH_SHORT).show()
                                        }
                                    ) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                                    }
                                    IconButton(
                                        onClick = {
                                            val sendIntent = Intent().apply {
                                                action = Intent.ACTION_SEND
                                                putExtra(Intent.EXTRA_TEXT, generatedStory)
                                                type = "text/plain"
                                            }
                                            context.startActivity(Intent.createChooser(sendIntent, "Share Story"))
                                        }
                                    ) {
                                        Icon(Icons.Default.Share, contentDescription = "Share")
                                    }
                                    IconButton(
                                        onClick = {
                                            viewModel.toggleFavorite(
                                                itemId = "STORY_${System.currentTimeMillis()}",
                                                itemType = "STORY",
                                                title = selectedCategory,
                                                subtitle = "پښتو خیالي نکل",
                                                content = generatedStory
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
                                    text = generatedStory,
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        lineHeight = 26.sp,
                                        fontSize = 15.sp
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
