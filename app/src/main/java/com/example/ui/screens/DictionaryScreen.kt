package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.DictionaryWord
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AntiqueGold

@Composable
fun DictionaryScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val allWords = remember { viewModel.repository.getDictionaryWords() }
    var searchQuery by remember { mutableStateOf("") }
    val favorites by viewModel.favorites.collectAsState()

    val filtered = remember(searchQuery) {
        if (searchQuery.isBlank()) allWords
        else allWords.filter {
            it.pashto.contains(searchQuery) ||
            it.english.contains(searchQuery, ignoreCase = true) ||
            it.urdu.contains(searchQuery) ||
            it.pronunciation.contains(searchQuery, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "📕 پښتو قاموس (Dictionary)",
                subtitle = "پښتو، اردو او انګلیسي تلفظ، مانا او بېلګې",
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
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("کلیمه په پښتو، اردو یا انګلیسي کې ولټوئ...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
            }

            items(filtered) { word ->
                val isFav = favorites.any { it.id == "WORD_${word.id}" }
                DictionaryWordCard(
                    word = word,
                    isFavorite = isFav,
                    onToggleFavorite = {
                        viewModel.toggleFavorite(
                            itemId = word.id,
                            itemType = "WORD",
                            title = word.pashto,
                            subtitle = word.english,
                            content = "${word.urdu}\n${word.examplePashto}"
                        )
                    },
                    onCopy = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val text = "${word.pashto} (${word.pronunciation})\nEnglish: ${word.english}\nUrdu: ${word.urdu}\nExample: ${word.examplePashto}"
                        clipboard.setPrimaryClip(ClipData.newPlainText("Pashto Word", text))
                        Toast.makeText(context, "کاپي شو / Copied", Toast.LENGTH_SHORT).show()
                    },
                    onShare = {
                        val text = "${word.pashto} (${word.pronunciation})\nEnglish: ${word.english}\nUrdu: ${word.urdu}\nExample: ${word.examplePashto}"
                        val sendIntent = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TEXT, text)
                            type = "text/plain"
                        }
                        context.startActivity(Intent.createChooser(sendIntent, "Share Word"))
                    },
                    onAskAi = {
                        viewModel.askAiAboutTopic(
                            "د '${word.pashto}' کلیمې نورې بېلګې او اشتقاق",
                            "مهرباني وکړئ د '${word.pashto}' کلیمې ژبنۍ ریښه، په ادبي شعرونو کې بېلګې او متضاد توري راکړئ."
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun DictionaryWordCard(
    word: DictionaryWord,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    onAskAi: () -> Unit
) {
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
                Column {
                    Text(
                        text = word.pashto,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )
                    Text(
                        text = "تلفظ: [${word.pronunciation}] • ${word.partOfSpeech}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }

                Row {
                    IconButton(onClick = onCopy) {
                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy", modifier = Modifier.size(20.dp))
                    }
                    IconButton(onClick = onShare) {
                        Icon(Icons.Default.Share, contentDescription = "Share", modifier = Modifier.size(20.dp))
                    }
                    IconButton(onClick = onToggleFavorite) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Star else Icons.Outlined.StarBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorite) AntiqueGold else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("🇬🇧 English: ${word.english}", style = MaterialTheme.typography.bodyMedium)
                    Text("🇵🇰 اردو: ${word.urdu}", style = MaterialTheme.typography.bodyMedium)
                    if (word.synonyms.isNotEmpty()) {
                        Text("🔄 مترادفات: ${word.synonyms.joinToString(", ")}", style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.primary))
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "💬 بېلګه: \"${word.examplePashto}\"",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium)
            )
            Text(
                text = "Meaning: ${word.exampleEnglish}",
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
            )

            Spacer(modifier = Modifier.height(12.dp))
            AskAiButton(topicTitle = word.pashto, onClick = onAskAi)
        }
    }
}
